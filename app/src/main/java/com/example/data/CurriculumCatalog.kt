package com.example.data

import com.example.model.AvaliacaoOption
import com.example.model.AvaliacaoTipoFiltro
import com.example.model.Bimestre
import com.example.model.ComponenteCurricular
import com.example.model.ComponenteCurricular.*
import com.example.model.HabilidadeBncc
import com.example.model.ParteDiversificada
import com.example.model.TurmaAno
import java.text.Collator
import java.util.Locale

object CurriculumCatalog {

    private val ptBrCollator: Collator = Collator.getInstance(
        Locale.Builder().setLanguage("pt").setRegion("BR").build()
    ).apply {
        strength = Collator.PRIMARY
    }

    val allSkillsByCode: Map<String, HabilidadeBncc> by lazy {
        buildMap {
            putAll(CurriculumSkillsLp.skills)
            putAll(CurriculumSkillsMa.skills)
            putAll(CurriculumSkillsHumanasNatureza.skills)
        }
    }

    /**
     * Lista deduplicada e ordenada alfabeticamente (pt-BR) dos gêneros textuais solicitados.
     * "Outros" permanece disponível como campo adicional para acréscimo docente.
     */
    val generosTextuaisPadrao: List<String> = listOf(
        "Cantiga",
        "Parlenda",
        "Receita",
        "Fábula",
        "Biografia",
        "Conto",
        "Conto de fadas",
        "Instruções",
        "Tirinhas e HQ",
        "Conto de mistério",
        "Notícia",
        "Adivinhas",
        "Lendas",
        "Crônica",
        "Diário",
        "Lista",
        "Carta",
        "Bilhete",
        "Artigo de opinião",
        "Anúncio",
        "Relato",
        "Artigo científico",
        "Entrevista",
        "Gêneros digitais"
    ).distinct().sortedWith(ptBrCollator)

    fun sortAlphabeticallyPtBr(items: Collection<String>): List<String> =
        items.distinct().sortedWith(ptBrCollator)

    val recursosPadrao: List<String> = listOf(
        "Livro didático",
        "Atividades impressas",
        "Vídeo",
        "Música",
        "Relógio",
        "Jogo",
        "Tinta",
        "Cartolina",
        "Sulfite",
        "Papel dobradura",
        "Jornal",
        "Projetor",
        "Notebook",
        "Tablets",
        "Instrumentos de medida",
        "Caneta hidrográfica",
        "Cola",
        "Tesoura",
        "Material não estruturado"
    )

    val avaliacoesPadrao: List<AvaliacaoOption> = listOf(
        AvaliacaoOption(
            nome = "Avaliação em processo",
            tipo = AvaliacaoTipoFiltro.PROCESSO,
            componentesIndicados = ComponenteCurricular.entries.toSet(),
            anosIndicados = setOf(1, 2, 3, 4, 5)
        ),
        AvaliacaoOption(
            nome = "ADR",
            tipo = AvaliacaoTipoFiltro.DIAGNOSTICA,
            componentesIndicados = setOf(LINGUA_PORTUGUESA, MATEMATICA),
            anosIndicados = setOf(1, 2, 3, 4, 5)
        ),
        AvaliacaoOption(
            nome = "Sondagem",
            tipo = AvaliacaoTipoFiltro.DIAGNOSTICA,
            componentesIndicados = ComponenteCurricular.entries.toSet(),
            anosIndicados = setOf(1, 2, 3, 4, 5)
        ),
        AvaliacaoOption(
            nome = "Avaliação bimestral",
            tipo = AvaliacaoTipoFiltro.PROCESSO,
            componentesIndicados = ComponenteCurricular.entries.toSet(),
            anosIndicados = setOf(1, 2, 3, 4, 5)
        ),
        AvaliacaoOption(
            nome = "Avaliação institucional",
            tipo = AvaliacaoTipoFiltro.INSTITUCIONAL_EXTERNA,
            componentesIndicados = ComponenteCurricular.entries.toSet(),
            anosIndicados = setOf(1, 2, 3, 4, 5)
        ),
        AvaliacaoOption(
            nome = "OMASP",
            tipo = AvaliacaoTipoFiltro.INSTITUCIONAL_EXTERNA,
            componentesIndicados = setOf(MATEMATICA),
            anosIndicados = setOf(3, 4, 5)
        ),
        AvaliacaoOption(
            nome = "Olimpíadas de Matemática",
            tipo = AvaliacaoTipoFiltro.INSTITUCIONAL_EXTERNA,
            componentesIndicados = setOf(MATEMATICA),
            anosIndicados = setOf(2, 3, 4, 5)
        )
    )

    fun skillsFor(
        ano: TurmaAno,
        bimestres: Set<Bimestre>,
        componente: ComponenteCurricular
    ): List<HabilidadeBncc> {
        if (bimestres.isEmpty()) return emptyList()
        return CurriculumBimestreIndex.codesFor(ano, bimestres, componente)
            .mapNotNull { allSkillsByCode[it] }
    }

    fun producaoTextoSkillsFor(
        ano: TurmaAno,
        bimestres: Set<Bimestre>
    ): List<HabilidadeBncc> =
        skillsFor(ano, bimestres, LINGUA_PORTUGUESA).filter { it.isProducaoTexto }

    fun diversificadasSkillsFor(
        ano: TurmaAno,
        bimestres: Set<Bimestre>,
        parte: ParteDiversificada
    ): List<HabilidadeBncc> {
        if (bimestres.isEmpty()) return emptyList()
        val result = LinkedHashMap<String, HabilidadeBncc>()
        ComponenteCurricular.docOrder.forEach { comp ->
            skillsFor(ano, bimestres, comp).forEach { hab ->
                if (parte in hab.partesDiversificadas) {
                    result[hab.codigo] = hab
                }
            }
        }
        return result.values.toList()
    }

    fun generateAdaptacaoInclusao(
        componente: ComponenteCurricular,
        habilidades: List<HabilidadeBncc>,
        generosLp: List<String> = emptyList()
    ): String {
        if (habilidades.isEmpty()) return ""
        val codigos = habilidades.joinToString(", ") { it.codigo }
        val objetosResumo = habilidades
            .map { it.objetoConhecimento }
            .distinct()
            .take(3)
            .joinToString("; ")

        return when (componente) {
            LINGUA_PORTUGUESA -> {
                val temProducao = habilidades.any { it.isProducaoTexto }
                val generosStr = if (generosLp.isNotEmpty()) {
                    " nos gêneros ${generosLp.joinToString(", ")}"
                } else {
                    ""
                }
                buildString {
                    append("Para as habilidades $codigos ($objetosResumo)$generosStr: ")
                    append("disponibilizar textos com fonte ampliada, alto contraste, leitura compartilhada com apoio visual/auditivo e comandos segmentados em etapas curtas. ")
                    if (temProducao) {
                        append("Na produção textual, ofertar banco de palavras com imagens, roteiro estruturado de frases, letras móveis, escriba ou digitação assistida, valorizando registros orais e expressões alternativas.")
                    } else {
                        append("Utilizar pareamento de palavras e imagens, marcações por cores para localizar informações no texto e mediação individualizada ou em duplas produtivas.")
                    }
                }
            }

            MATEMATICA -> {
                buildString {
                    append("Para as habilidades $codigos ($objetosResumo): ")
                    append("empregar material concreto e manipulável (material dourado, tampinhas, ábaco, jogos e cartelas escalonadas), enunciados objetivos com apoio pictórico e passo a passo visual das operações. ")
                    append("Permitir registros alternativos de resolução, tempo estendido e mediação próxima em atividades de contagem, medidas ou leitura de tabelas.")
                }
            }

            CIENCIAS -> {
                buildString {
                    append("Para as habilidades $codigos ($objetosResumo): ")
                    append("priorizar experimentação prática multissensorial, modelos táteis, imagens reais e vídeos curtos com legenda/audiodescrição. ")
                    append("Adaptar registros de observação por meio de desenhos, esquemas guiados ou seleção de cartões visuais.")
                }
            }

            HISTORIA -> {
                buildString {
                    append("Para as habilidades $codigos ($objetosResumo): ")
                    append("trabalhar com linhas do tempo visuais, fotografias, objetos concretos e relatos orais em linguagem acessível. ")
                    append("Oferecer roteiros guiados de perguntas curtas e valorizar a expressão oral, dramatizações ou colagens na compreensão de memórias e fatos históricos.")
                }
            }

            GEOGRAFIA -> {
                buildString {
                    append("Para as habilidades $codigos ($objetosResumo): ")
                    append("utilizar mapas táteis ou com legendas por cores e pictogramas, maquetes do entorno escolar e imagens comparativas de grande formato. ")
                    append("Sistematizar conceitos espaciais a partir da vivência corporal do estudante, com orientações diretas e atividades em grupo colaborativo.")
                }
            }
        }
    }

    fun generateAdaptacaoDiversificadas(
        habilidadesPorParte: Map<ParteDiversificada, List<HabilidadeBncc>>
    ): String {
        val ativas = habilidadesPorParte.filterValues { it.isNotEmpty() }
        if (ativas.isEmpty()) return ""
        val eixos = ativas.keys.joinToString(", ") { it.title }
        val codigos = ativas.values.flatten().map { it.codigo }.distinct().joinToString(", ")
        return "Nos eixos $eixos ($codigos): garantir acessibilidade comunicacional com rodas de conversa mediadas, recursos visuais e táteis, atividades colaborativas em pequenos grupos e flexibilização dos formatos de registro (oral, desenho, colagem ou apoio digital)."
    }
}
