package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CurriculumCatalog
import com.example.data.UserPrefsRepository
import com.example.export.DocxGenerator
import com.example.model.AvaliacaoOption
import com.example.model.AvaliacaoTipoFiltro
import com.example.model.Bimestre
import com.example.model.ComponenteCurricular
import com.example.model.ComponenteCurricular.*
import com.example.model.HabilidadeBncc
import com.example.model.MesPlanejamento
import com.example.model.ParteDiversificada
import com.example.model.PlanejamentoDocumentoData
import com.example.model.PlanejamentoLinhaDoc
import com.example.model.TurmaAno
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.OutputStream
import java.util.Calendar

enum class PlannerStep(val index: Int, val label: String) {
    DADOS_GERAIS(0, "Dados"),
    COMPONENTES(1, "Componentes"),
    DIVERSIFICADAS(2, "Diversificadas"),
    RECURSOS_AVALIACAO(3, "Recursos"),
    REVISAO_EXPORTAR(4, "Word (.docx)")
}

data class PlannerUiState(
    val currentStep: PlannerStep = PlannerStep.DADOS_GERAIS,
    val turma: TurmaAno = TurmaAno.ANO_1,
    val mes: MesPlanejamento = currentDefaultMonth(),
    val selectedBimestres: Set<Bimestre> = setOf(Bimestre.BIMESTRE_1),
    val anoCorrente: Int = Calendar.getInstance().get(Calendar.YEAR),
    val unidadeEscolar: String = "",
    val professor: String = "",
    val observacoes: String = "",

    // Passo 2: Componentes Curriculares
    val activeComponenteTab: ComponenteCurricular = LINGUA_PORTUGUESA,
    val skillSearchQuery: String = "",
    val selectedSkills: Map<ComponenteCurricular, Set<String>> = emptyMap(),
    val lpSubTab: Int = 0, // 0 = Habilidades Gerais + Gêneros, 1 = Produção de Texto
    val selectedGenerosLp: Set<String> = emptySet(),
    val customGenerosLp: Set<String> = emptySet(),

    // Passo 3: Partes Diversificadas
    val activeDiversificadaTab: ParteDiversificada = ParteDiversificada.CULTURA_DE_PAZ,
    val selectedDiversificadas: Map<ParteDiversificada, Set<String>> = emptyMap(),

    // Passo 4: Recursos e Avaliação
    val activeRecursoAvaliacaoTab: Int = 0, // 0 = Recursos, 1 = Avaliação
    val targetComponenteConfig: ComponenteCurricular = LINGUA_PORTUGUESA,
    val selectedRecursos: Map<ComponenteCurricular, Set<String>> = emptyMap(),
    val customRecursos: Set<String> = emptySet(),
    val selectedAvaliacoes: Map<ComponenteCurricular, Set<String>> = emptyMap(),
    val customAvaliacoes: Set<String> = emptySet(),
    val avaliacaoFilterTipo: AvaliacaoTipoFiltro = AvaliacaoTipoFiltro.TODAS,
    val somenteAvaliacoesIndicadas: Boolean = false,

    // Passo 5: Revisão e Inclusão
    val estrategiasPersonalizadas: Map<ComponenteCurricular, String> = emptyMap(),
    val adaptacoesInclusao: Map<ComponenteCurricular, String> = emptyMap(),
    val adaptacaoEditedManually: Set<ComponenteCurricular> = emptySet(),
    val adaptacaoDiversificadas: String = "",
    val adaptacaoDiversificadasEdited: Boolean = false,
    val isExporting: Boolean = false
) {
    val allAvailableGenerosLp: List<String>
        get() = CurriculumCatalog.sortAlphabeticallyPtBr(
            CurriculumCatalog.generosTextuaisPadrao + customGenerosLp
        )

    val allAvailableRecursos: List<String>
        get() = (CurriculumCatalog.recursosPadrao + customRecursos.sorted()).distinct()

    val allAvaliacaoOptions: List<AvaliacaoOption>
        get() = CurriculumCatalog.avaliacoesPadrao + customAvaliacoes.sorted().map { nome ->
            AvaliacaoOption(
                nome = nome,
                tipo = AvaliacaoTipoFiltro.PROCESSO,
                isCustom = true
            )
        }

    fun filteredAvaliacoes(): List<AvaliacaoOption> {
        return allAvaliacaoOptions.filter { option ->
            val matchesTipo = avaliacaoFilterTipo == AvaliacaoTipoFiltro.TODAS || option.tipo == avaliacaoFilterTipo
            val matchesIndicacao = !somenteAvaliacoesIndicadas || option.isCustom ||
                (targetComponenteConfig in option.componentesIndicados && turma.ano in option.anosIndicados)
            matchesTipo && matchesIndicacao
        }
    }

    fun totalSelectedSkillsCount(): Int =
        selectedSkills.values.sumOf { it.size } + selectedDiversificadas.values.sumOf { it.size }
}

private fun currentDefaultMonth(): MesPlanejamento {
    val calMonth = Calendar.getInstance().get(Calendar.MONTH) + 1
    return MesPlanejamento.entries.firstOrNull { it.numero == calMonth } ?: MesPlanejamento.MARCO
}

class PlannerViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsRepo = UserPrefsRepository(application.applicationContext)

    private val _uiState = MutableStateFlow(PlannerUiState())
    val uiState: StateFlow<PlannerUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            prefsRepo.prefsFlow.collect { saved ->
                _uiState.update { state ->
                    state.copy(
                        unidadeEscolar = state.unidadeEscolar.ifBlank { saved.unidadeEscolar },
                        professor = state.professor.ifBlank { saved.professor },
                        customGenerosLp = state.customGenerosLp + saved.customGeneros,
                        customRecursos = state.customRecursos + saved.customRecursos,
                        customAvaliacoes = state.customAvaliacoes + saved.customAvaliacoes
                    )
                }
            }
        }
    }

    fun setStep(step: PlannerStep) {
        _uiState.update { it.copy(currentStep = step) }
        if (step == PlannerStep.REVISAO_EXPORTAR) {
            refreshAutoInclusaoSuggestions(force = false)
        }
    }

    fun nextStep() {
        val nextIndex = (_uiState.value.currentStep.index + 1).coerceAtMost(PlannerStep.entries.lastIndex)
        setStep(PlannerStep.entries[nextIndex])
    }

    fun previousStep() {
        val prevIndex = (_uiState.value.currentStep.index - 1).coerceAtLeast(0)
        setStep(PlannerStep.entries[prevIndex])
    }

    fun selectTurma(turma: TurmaAno) {
        _uiState.update { state ->
            val prunedSkills = pruneSelectedSkills(turma, state.selectedBimestres, state.selectedSkills)
            val prunedDiv = pruneDiversificadas(turma, state.selectedBimestres, state.selectedDiversificadas)
            state.copy(
                turma = turma,
                selectedSkills = prunedSkills,
                selectedDiversificadas = prunedDiv
            )
        }
        refreshAutoInclusaoSuggestions(force = false)
    }

    fun selectMes(mes: MesPlanejamento) {
        _uiState.update { it.copy(mes = mes) }
    }

    fun toggleBimestre(bimestre: Bimestre) {
        _uiState.update { state ->
            val current = state.selectedBimestres
            val updated = if (bimestre in current) {
                if (current.size > 1) current - bimestre else current
            } else {
                current + bimestre
            }
            val prunedSkills = pruneSelectedSkills(state.turma, updated, state.selectedSkills)
            val prunedDiv = pruneDiversificadas(state.turma, updated, state.selectedDiversificadas)
            state.copy(
                selectedBimestres = updated,
                selectedSkills = prunedSkills,
                selectedDiversificadas = prunedDiv
            )
        }
        refreshAutoInclusaoSuggestions(force = false)
    }

    fun updateUnidadeEscolar(value: String) {
        _uiState.update { it.copy(unidadeEscolar = value) }
        persistTeacherInfo()
    }

    fun updateProfessor(value: String) {
        _uiState.update { it.copy(professor = value) }
        persistTeacherInfo()
    }

    fun updateObservacoes(value: String) {
        _uiState.update { it.copy(observacoes = value) }
    }

    private fun persistTeacherInfo() {
        val state = _uiState.value
        viewModelScope.launch {
            prefsRepo.saveTeacherInfo(state.unidadeEscolar, state.professor)
        }
    }

    // ==================== Componentes Curriculares ====================

    fun selectComponenteTab(componente: ComponenteCurricular) {
        _uiState.update { it.copy(activeComponenteTab = componente, skillSearchQuery = "") }
    }

    fun setLpSubTab(tab: Int) {
        _uiState.update { it.copy(lpSubTab = tab) }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(skillSearchQuery = query) }
    }

    fun toggleSkill(componente: ComponenteCurricular, codigo: String) {
        _uiState.update { state ->
            val currentSet = state.selectedSkills[componente] ?: emptySet()
            val updatedSet = if (codigo in currentSet) currentSet - codigo else currentSet + codigo
            state.copy(selectedSkills = state.selectedSkills + (componente to updatedSet))
        }
        refreshAutoInclusaoSuggestions(force = false)
    }

    fun selectAllVisibleSkills(componente: ComponenteCurricular, visibleCodes: List<String>) {
        if (visibleCodes.isEmpty()) return
        _uiState.update { state ->
            val currentSet = state.selectedSkills[componente] ?: emptySet()
            state.copy(selectedSkills = state.selectedSkills + (componente to (currentSet + visibleCodes)))
        }
        refreshAutoInclusaoSuggestions(force = false)
    }

    fun clearSkillsFor(componente: ComponenteCurricular, onlyCodes: List<String>? = null) {
        _uiState.update { state ->
            val currentSet = state.selectedSkills[componente] ?: emptySet()
            val updatedSet = if (onlyCodes == null) emptySet() else currentSet - onlyCodes.toSet()
            state.copy(selectedSkills = state.selectedSkills + (componente to updatedSet))
        }
        refreshAutoInclusaoSuggestions(force = false)
    }

    fun toggleGeneroLp(genero: String) {
        _uiState.update { state ->
            val updated = if (genero in state.selectedGenerosLp) {
                state.selectedGenerosLp - genero
            } else {
                state.selectedGenerosLp + genero
            }
            state.copy(selectedGenerosLp = updated)
        }
        refreshAutoInclusaoSuggestions(force = false)
    }

    fun addCustomGeneroLp(raw: String) {
        val clean = raw.trim().replaceFirstChar { it.uppercase() }
        if (clean.isBlank()) return
        _uiState.update { state ->
            state.copy(
                customGenerosLp = state.customGenerosLp + clean,
                selectedGenerosLp = state.selectedGenerosLp + clean
            )
        }
        viewModelScope.launch { prefsRepo.addCustomGenero(clean) }
        refreshAutoInclusaoSuggestions(force = false)
    }

    // ==================== Partes Diversificadas ====================

    fun selectDiversificadaTab(parte: ParteDiversificada) {
        _uiState.update { it.copy(activeDiversificadaTab = parte) }
    }

    fun toggleDiversificadaSkill(parte: ParteDiversificada, codigo: String) {
        _uiState.update { state ->
            val currentSet = state.selectedDiversificadas[parte] ?: emptySet()
            val updatedSet = if (codigo in currentSet) currentSet - codigo else currentSet + codigo
            state.copy(selectedDiversificadas = state.selectedDiversificadas + (parte to updatedSet))
        }
        refreshAutoInclusaoSuggestions(force = false)
    }

    fun selectAllDiversificadasFor(parte: ParteDiversificada) {
        val state = _uiState.value
        val codes = CurriculumCatalog.diversificadasSkillsFor(state.turma, state.selectedBimestres, parte)
            .map { it.codigo }
        _uiState.update { current ->
            val existing = current.selectedDiversificadas[parte] ?: emptySet()
            current.copy(selectedDiversificadas = current.selectedDiversificadas + (parte to (existing + codes)))
        }
        refreshAutoInclusaoSuggestions(force = false)
    }

    fun clearDiversificadasFor(parte: ParteDiversificada) {
        _uiState.update { current ->
            current.copy(selectedDiversificadas = current.selectedDiversificadas + (parte to emptySet()))
        }
        refreshAutoInclusaoSuggestions(force = false)
    }

    // ==================== Recursos & Avaliação ====================

    fun setRecursoAvaliacaoTab(tab: Int) {
        _uiState.update { it.copy(activeRecursoAvaliacaoTab = tab) }
    }

    fun setTargetComponenteConfig(componente: ComponenteCurricular) {
        _uiState.update { it.copy(targetComponenteConfig = componente) }
    }

    fun toggleRecurso(recurso: String) {
        _uiState.update { state ->
            val comp = state.targetComponenteConfig
            val currentSet = state.selectedRecursos[comp] ?: emptySet()
            val updatedSet = if (recurso in currentSet) currentSet - recurso else currentSet + recurso
            state.copy(selectedRecursos = state.selectedRecursos + (comp to updatedSet))
        }
    }

    fun applyRecursosToAllComponents() {
        _uiState.update { state ->
            val base = state.selectedRecursos[state.targetComponenteConfig] ?: emptySet()
            val updatedMap = ComponenteCurricular.entries.associateWith { base }
            state.copy(selectedRecursos = updatedMap)
        }
    }

    fun addCustomRecurso(raw: String) {
        val clean = raw.trim().replaceFirstChar { it.uppercase() }
        if (clean.isBlank()) return
        _uiState.update { state ->
            val comp = state.targetComponenteConfig
            val currentSet = state.selectedRecursos[comp] ?: emptySet()
            state.copy(
                customRecursos = state.customRecursos + clean,
                selectedRecursos = state.selectedRecursos + (comp to (currentSet + clean))
            )
        }
        viewModelScope.launch { prefsRepo.addCustomRecurso(clean) }
    }

    fun setAvaliacaoFilterTipo(tipo: AvaliacaoTipoFiltro) {
        _uiState.update { it.copy(avaliacaoFilterTipo = tipo) }
    }

    fun setSomenteAvaliacoesIndicadas(only: Boolean) {
        _uiState.update { it.copy(somenteAvaliacoesIndicadas = only) }
    }

    fun toggleAvaliacao(nome: String) {
        _uiState.update { state ->
            val comp = state.targetComponenteConfig
            val currentSet = state.selectedAvaliacoes[comp] ?: emptySet()
            val updatedSet = if (nome in currentSet) currentSet - nome else currentSet + nome
            state.copy(selectedAvaliacoes = state.selectedAvaliacoes + (comp to updatedSet))
        }
    }

    fun applyAvaliacoesToAllComponents() {
        _uiState.update { state ->
            val base = state.selectedAvaliacoes[state.targetComponenteConfig] ?: emptySet()
            val updatedMap = ComponenteCurricular.entries.associateWith { base }
            state.copy(selectedAvaliacoes = updatedMap)
        }
    }

    fun addCustomAvaliacao(raw: String) {
        val clean = raw.trim().replaceFirstChar { it.uppercase() }
        if (clean.isBlank()) return
        _uiState.update { state ->
            val comp = state.targetComponenteConfig
            val currentSet = state.selectedAvaliacoes[comp] ?: emptySet()
            state.copy(
                customAvaliacoes = state.customAvaliacoes + clean,
                selectedAvaliacoes = state.selectedAvaliacoes + (comp to (currentSet + clean))
            )
        }
        viewModelScope.launch { prefsRepo.addCustomAvaliacao(clean) }
    }

    // ==================== Revisão, Inclusão e Exportação ====================

    fun updateEstrategiaPersonalizada(componente: ComponenteCurricular, text: String) {
        _uiState.update { state ->
            state.copy(estrategiasPersonalizadas = state.estrategiasPersonalizadas + (componente to text))
        }
    }

    fun updateAdaptacaoInclusao(componente: ComponenteCurricular, text: String) {
        _uiState.update { state ->
            state.copy(
                adaptacoesInclusao = state.adaptacoesInclusao + (componente to text),
                adaptacaoEditedManually = state.adaptacaoEditedManually + componente
            )
        }
    }

    fun updateAdaptacaoDiversificadas(text: String) {
        _uiState.update { state ->
            state.copy(
                adaptacaoDiversificadas = text,
                adaptacaoDiversificadasEdited = true
            )
        }
    }

    fun regenerateInclusaoFor(componente: ComponenteCurricular) {
        _uiState.update { state ->
            val skills = selectedSkillsListFor(state, componente)
            val generos = if (componente == LINGUA_PORTUGUESA) {
                CurriculumCatalog.sortAlphabeticallyPtBr(state.selectedGenerosLp)
            } else {
                emptyList()
            }
            val suggestion = CurriculumCatalog.generateAdaptacaoInclusao(componente, skills, generos)
            state.copy(
                adaptacoesInclusao = state.adaptacoesInclusao + (componente to suggestion),
                adaptacaoEditedManually = state.adaptacaoEditedManually - componente
            )
        }
    }

    fun refreshAutoInclusaoSuggestions(force: Boolean = false) {
        _uiState.update { state ->
            val newMap = state.adaptacoesInclusao.toMutableMap()
            val generosOrdenados = CurriculumCatalog.sortAlphabeticallyPtBr(state.selectedGenerosLp)
            ComponenteCurricular.docOrder.forEach { comp ->
                if (force || comp !in state.adaptacaoEditedManually) {
                    val skills = selectedSkillsListFor(state, comp)
                    val suggestion = CurriculumCatalog.generateAdaptacaoInclusao(
                        componente = comp,
                        habilidades = skills,
                        generosLp = if (comp == LINGUA_PORTUGUESA) generosOrdenados else emptyList()
                    )
                    newMap[comp] = suggestion
                }
            }
            val divMap = state.selectedDiversificadas.mapValues { (_, codes) ->
                codes.mapNotNull { CurriculumCatalog.allSkillsByCode[it] }
            }
            val newDivSuggestion = if (force || !state.adaptacaoDiversificadasEdited) {
                CurriculumCatalog.generateAdaptacaoDiversificadas(divMap)
            } else {
                state.adaptacaoDiversificadas
            }
            state.copy(
                adaptacoesInclusao = newMap,
                adaptacaoEditedManually = if (force) emptySet() else state.adaptacaoEditedManually,
                adaptacaoDiversificadas = newDivSuggestion,
                adaptacaoDiversificadasEdited = if (force) false else state.adaptacaoDiversificadasEdited
            )
        }
    }

    fun buildDocumentoData(): PlanejamentoDocumentoData {
        val state = _uiState.value
        val generosOrdenados = CurriculumCatalog.sortAlphabeticallyPtBr(state.selectedGenerosLp)

        val linhasComponentes = ComponenteCurricular.docOrder.map { comp ->
            val skills = selectedSkillsListFor(state, comp)
            val unidadeObjetoText = if (skills.isEmpty()) {
                "Nenhuma habilidade selecionada para o mês."
            } else {
                skills.groupBy { it.unidadeTematica }
                    .entries
                    .joinToString("\n\n") { (unidade, list) ->
                        val objetos = list.map { it.objetoConhecimento }.distinct().joinToString("; ")
                        "• $unidade:\n$objetos"
                    }
            }

            val habilidadesText = if (skills.isEmpty()) {
                "—"
            } else if (comp == LINGUA_PORTUGUESA) {
                val gerais = skills.filter { !it.isProducaoTexto }
                val producao = skills.filter { it.isProducaoTexto }
                buildString {
                    if (gerais.isNotEmpty()) {
                        append(gerais.joinToString("\n\n") { it.textoCompleto })
                    }
                    if (producao.isNotEmpty()) {
                        if (isNotEmpty()) append("\n\n")
                        append("Produção de Texto:\n")
                        append(producao.joinToString("\n\n") { it.textoCompleto })
                    }
                }
            } else {
                skills.joinToString("\n\n") { it.textoCompleto }
            }

            val col3 = when (comp) {
                LINGUA_PORTUGUESA -> {
                    val generosTexto = if (generosOrdenados.isEmpty()) {
                        "Gêneros Textuais: (a definir)"
                    } else {
                        "Gêneros Textuais:\n" + generosOrdenados.joinToString(", ")
                    }
                    val extra = state.estrategiasPersonalizadas[comp]?.trim().orEmpty()
                    if (extra.isNotEmpty()) "$generosTexto\n\n$extra" else generosTexto
                }
                else -> {
                    state.estrategiasPersonalizadas[comp]?.trim()
                        ?.ifBlank { "Aulas dialogadas, atividades práticas e registro sistemático." }
                        ?: "Aulas dialogadas, atividades práticas e registro sistemático."
                }
            }

            val recursosList = state.selectedRecursos[comp].orEmpty().toList()
            val recursosText = if (recursosList.isEmpty()) "—" else recursosList.joinToString(", ")

            val avaliacoesList = state.selectedAvaliacoes[comp].orEmpty().toList()
            val avaliacoesText = if (avaliacoesList.isEmpty()) "—" else avaliacoesList.joinToString(", ")

            val adaptacao = state.adaptacoesInclusao[comp].orEmpty().ifBlank {
                CurriculumCatalog.generateAdaptacaoInclusao(
                    comp,
                    skills,
                    if (comp == LINGUA_PORTUGUESA) generosOrdenados else emptyList()
                ).ifBlank { "Flexibilização conforme necessidades específicas dos estudantes da turma." }
            }

            PlanejamentoLinhaDoc(
                tituloLinha = comp.docHeader,
                unidadeTematicaObjeto = unidadeObjetoText,
                habilidades = habilidadesText,
                coluna3EstrategiasOuGeneros = col3,
                recursos = recursosText,
                avaliacao = avaliacoesText,
                adaptacaoInclusao = adaptacao
            )
        }

        val divSelecionadas = state.selectedDiversificadas.mapValues { (_, codes) ->
            codes.mapNotNull { CurriculumCatalog.allSkillsByCode[it] }
        }.filterValues { it.isNotEmpty() }

        val linhaDiv = if (divSelecionadas.isNotEmpty()) {
            val eixosStr = divSelecionadas.keys.joinToString("\n") { "• ${it.title}" }
            val habsStr = divSelecionadas.entries.joinToString("\n\n") { (parte, list) ->
                "${parte.title}:\n" + list.joinToString("\n") { it.textoCompleto }
            }
            val allRecursos = state.selectedRecursos.values.flatten().distinct()
            val allAval = state.selectedAvaliacoes.values.flatten().distinct()
            PlanejamentoLinhaDoc(
                tituloLinha = "PARTES DIVERSIFICADAS",
                unidadeTematicaObjeto = eixosStr,
                habilidades = habsStr,
                coluna3EstrategiasOuGeneros = "Projetos interdisciplinares, rodas de conversa e vivências integradoras.",
                recursos = if (allRecursos.isEmpty()) "—" else allRecursos.joinToString(", "),
                avaliacao = if (allAval.isEmpty()) "Avaliação em processo" else allAval.joinToString(", "),
                adaptacaoInclusao = state.adaptacaoDiversificadas.ifBlank {
                    CurriculumCatalog.generateAdaptacaoDiversificadas(divSelecionadas)
                }
            )
        } else {
            null
        }

        return PlanejamentoDocumentoData(
            unidadeEscolar = state.unidadeEscolar.trim(),
            professor = state.professor.trim(),
            mes = state.mes,
            anoCorrente = state.anoCorrente,
            turma = state.turma,
            bimestres = state.selectedBimestres.sortedBy { it.numero },
            linhasComponentes = linhasComponentes,
            linhaPartesDiversificadas = linhaDiv,
            observacoes = state.observacoes.trim()
        )
    }

    fun suggestedFileName(): String {
        val state = _uiState.value
        val turmaSlug = state.turma.label.replace(" ", "_").replace("º", "")
        val mesSlug = state.mes.label
        return "Planejamento_Mensal_${turmaSlug}_${mesSlug}_${state.anoCorrente}.docx"
    }

    suspend fun exportDocxToStream(outputStream: OutputStream): Result<Unit> {
        _uiState.update { it.copy(isExporting = true) }
        return try {
            val docData = buildDocumentoData()
            withContext(Dispatchers.IO) {
                DocxGenerator.writeToStream(docData, outputStream)
            }
            Result.success(Unit)
        } catch (t: Throwable) {
            Result.failure(t)
        } finally {
            _uiState.update { it.copy(isExporting = false) }
        }
    }

    private fun selectedSkillsListFor(
        state: PlannerUiState,
        componente: ComponenteCurricular
    ): List<HabilidadeBncc> {
        val selectedCodes = state.selectedSkills[componente] ?: emptySet()
        if (selectedCodes.isEmpty()) return emptyList()
        return CurriculumCatalog.skillsFor(state.turma, state.selectedBimestres, componente)
            .filter { it.codigo in selectedCodes }
    }

    private fun pruneSelectedSkills(
        turma: TurmaAno,
        bimestres: Set<Bimestre>,
        current: Map<ComponenteCurricular, Set<String>>
    ): Map<ComponenteCurricular, Set<String>> {
        return current.mapValues { (comp, codes) ->
            val validCodes = CurriculumCatalog.skillsFor(turma, bimestres, comp).map { it.codigo }.toSet()
            codes.intersect(validCodes)
        }
    }

    private fun pruneDiversificadas(
        turma: TurmaAno,
        bimestres: Set<Bimestre>,
        current: Map<ParteDiversificada, Set<String>>
    ): Map<ParteDiversificada, Set<String>> {
        return current.mapValues { (parte, codes) ->
            val validCodes = CurriculumCatalog.diversificadasSkillsFor(turma, bimestres, parte)
                .map { it.codigo }.toSet()
            codes.intersect(validCodes)
        }
    }
}
