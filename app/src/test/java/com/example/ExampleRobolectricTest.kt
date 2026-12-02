package com.example

import android.app.Application
import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.CurriculumBimestreIndex
import com.example.data.CurriculumCatalog
import com.example.export.DocxGenerator
import com.example.model.AvaliacaoTipoFiltro
import com.example.model.Bimestre
import com.example.model.ComponenteCurricular
import com.example.model.MesPlanejamento
import com.example.model.ParteDiversificada
import com.example.model.TurmaAno
import com.example.ui.PlannerViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.io.ByteArrayInputStream
import java.text.Collator
import java.util.Locale
import java.util.zip.ZipInputStream
import javax.xml.parsers.DocumentBuilderFactory

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `app name matches Plano Mensal`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Plano Mensal", appName)
    }

    @Test
    fun `every indexed BNCC code resolves in CurriculumCatalog`() {
        val missing = mutableListOf<String>()
        for (ano in TurmaAno.entries) {
            for (bim in Bimestre.entries) {
                for (comp in ComponenteCurricular.entries) {
                    val codes = CurriculumBimestreIndex.codesFor(ano, setOf(bim), comp)
                    assertTrue(
                        "Expected non-empty skills for $ano $bim $comp",
                        codes.isNotEmpty()
                    )
                    codes.forEach { code ->
                        if (CurriculumCatalog.allSkillsByCode[code] == null) {
                            missing.add("$ano-$bim-$comp:$code")
                        }
                    }
                }
            }
        }
        assertTrue("Missing BNCC skill definitions: $missing", missing.isEmpty())
    }

    @Test
    fun `generos textuais are deduplicated and sorted in Portuguese alphabetical order`() {
        val generos = CurriculumCatalog.generosTextuaisPadrao
        assertEquals(generos.distinct().size, generos.size)
        assertEquals(1, generos.count { it == "Diário" })

        val collator = Collator.getInstance(
            Locale.Builder().setLanguage("pt").setRegion("BR").build()
        ).apply { strength = Collator.PRIMARY }
        val expected = generos.sortedWith(collator)
        assertEquals(expected, generos)
        assertEquals("Adivinhas", generos.first())
    }

    @Test
    fun `producao de texto returns exclusively text production skills`() {
        for (ano in TurmaAno.entries) {
            val ptSkills = CurriculumCatalog.producaoTextoSkillsFor(ano, Bimestre.entries.toSet())
            assertTrue("Expected Produção de Texto skills for $ano", ptSkills.isNotEmpty())
            assertTrue(
                "Found non-production skill in Produção de Texto area",
                ptSkills.all { it.isProducaoTexto }
            )
        }
    }

    @Test
    fun `partes diversificadas return skills across all 4 axes`() {
        val bims = Bimestre.entries.toSet()
        for (parte in ParteDiversificada.entries) {
            val skills = CurriculumCatalog.diversificadasSkillsFor(TurmaAno.ANO_3, bims, parte)
            assertTrue("Expected articulated skills for $parte", skills.isNotEmpty())
            assertTrue(skills.all { parte in it.partesDiversificadas })
        }
    }

    @Test
    fun `viewmodel filters evaluations dynamically and builds valid editable docx`() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val vm = PlannerViewModel(app)

        vm.selectTurma(TurmaAno.ANO_4)
        vm.selectMes(MesPlanejamento.MAIO)
        vm.toggleBimestre(Bimestre.BIMESTRE_2)
        vm.updateUnidadeEscolar("EMEF Paulo Freire")
        vm.updateProfessor("Prof. Ana Beatriz")
        vm.updateObservacoes("Projeto Leitura na Escola.")

        // Seleciona habilidades de LP, Produção de Texto e Matemática
        vm.toggleSkill(ComponenteCurricular.LINGUA_PORTUGUESA, "EF04LP03")
        vm.toggleSkill(ComponenteCurricular.LINGUA_PORTUGUESA, "EF35LP07") // Produção de Texto
        vm.toggleSkill(ComponenteCurricular.MATEMATICA, "EF04MA06")

        // Gêneros textuais incluindo item customizado em ordem alfabética
        vm.toggleGeneroLp("Fábula")
        vm.addCustomGeneroLp("cordel")
        val availableGeneros = vm.uiState.value.allAvailableGenerosLp
        assertTrue(availableGeneros.indexOf("Cordel") < availableGeneros.indexOf("Fábula"))

        // Parte diversificada
        vm.toggleDiversificadaSkill(ParteDiversificada.INOVACAO_TECNOLOGIA, "EF04MA18")

        // Recursos e filtro dinâmico de avaliações
        vm.setTargetComponenteConfig(ComponenteCurricular.MATEMATICA)
        vm.toggleRecurso("Livro didático")
        vm.addCustomRecurso("Material Dourado")

        vm.setAvaliacaoFilterTipo(AvaliacaoTipoFiltro.INSTITUCIONAL_EXTERNA)
        vm.setSomenteAvaliacoesIndicadas(true)
        val filteredMat = vm.uiState.value.filteredAvaliacoes().map { it.nome }
        assertTrue("OMASP" in filteredMat)
        assertTrue("Olimpíadas de Matemática" in filteredMat)
        assertFalse("ADR" in filteredMat)

        vm.setTargetComponenteConfig(ComponenteCurricular.LINGUA_PORTUGUESA)
        val filteredLp = vm.uiState.value.filteredAvaliacoes().map { it.nome }
        assertFalse("OMASP" in filteredLp)

        vm.toggleAvaliacao("Avaliação institucional")
        vm.applyAvaliacoesToAllComponents()
        vm.toggleAvaliacao("Sondagem")

        // Atualiza sugestões de inclusão e gera bytes do Word (.docx)
        vm.refreshAutoInclusaoSuggestions(force = true)
        val docData = vm.buildDocumentoData()
        val docxBytes = DocxGenerator.generateBytes(docData)
        assertTrue(docxBytes.isNotEmpty())

        // Valida estrutura ZIP OOXML e conteúdo XML bem formado
        val entries = mutableMapOf<String, String>()
        ZipInputStream(ByteArrayInputStream(docxBytes)).use { zis ->
            var entry = zis.nextEntry
            while (entry != null) {
                entries[entry.name] = zis.readBytes().toString(Charsets.UTF_8)
                entry = zis.nextEntry
            }
        }

        assertTrue(entries.containsKey("[Content_Types].xml"))
        assertTrue(entries.containsKey("_rels/.rels"))
        assertTrue(entries.containsKey("word/_rels/document.xml.rels"))
        assertTrue(entries.containsKey("word/styles.xml"))
        val documentXml = entries["word/document.xml"]
        assertNotNull(documentXml)

        // Verifica XML parser sem erros
        val factory = DocumentBuilderFactory.newInstance().apply { isNamespaceAware = true }
        val parsed = factory.newDocumentBuilder().parse(ByteArrayInputStream(documentXml!!.toByteArray()))
        assertEquals("w:document", parsed.documentElement.tagName)

        // Verifica elementos exigidos pelo usuário
        assertTrue(documentXml.contains("Planejamento Mensal"))
        assertTrue(documentXml.contains("EMEF Paulo Freire"))
        assertTrue(documentXml.contains("Prof. Ana Beatriz"))
        assertTrue(documentXml.contains("Maio"))
        assertTrue(documentXml.contains("4º ano"))
        assertTrue(documentXml.contains("1º Bimestre, 2º Bimestre"))
        assertTrue(documentXml.contains("LÍNGUA PORTUGUESA"))
        assertTrue(documentXml.contains("Cordel, Fábula"))
        assertTrue(documentXml.contains("EF04LP03"))
        assertTrue(documentXml.contains("Produção de Texto:"))
        assertTrue(documentXml.contains("EF35LP07"))
        assertTrue(documentXml.contains("Material Dourado"))
        assertTrue(documentXml.contains("PARTES DIVERSIFICADAS"))
        assertTrue(documentXml.contains("Adaptação/ flexibilização curricular"))
        assertTrue(documentXml.contains("Projeto Leitura na Escola."))
    }
}
