package com.example.export

import com.example.model.PlanejamentoDocumentoData
import com.example.model.PlanejamentoLinhaDoc
import java.io.ByteArrayOutputStream
import java.io.OutputStream
import java.nio.charset.StandardCharsets
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

/**
 * Gera um arquivo Microsoft Word (.docx) compatível e editável no padrão OOXML,
 * estruturado conforme o modelo oficial de Planejamento Mensal em paisagem (A4).
 */
object DocxGenerator {

    private const val COLOR_TEAL = "2F555B"
    private const val COLOR_HEADER_BG = "EAF1F2"
    private const val COLOR_DIVERSIFICADAS_BG = "F5F3EE"
    private const val COLOR_BORDER = "333333"
    private const val COLOR_TEXT = "1A1A1A"

    // Larguras em twips (paisagem A4: 16838 - 1440 margens = 15398 twips úteis)
    private val COL_WIDTHS = intArrayOf(2300, 4298, 2400, 1900, 1700, 2800)

    fun generateBytes(data: PlanejamentoDocumentoData): ByteArray {
        val baos = ByteArrayOutputStream()
        writeToStream(data, baos)
        return baos.toByteArray()
    }

    fun writeToStream(data: PlanejamentoDocumentoData, outputStream: OutputStream) {
        ZipOutputStream(outputStream, StandardCharsets.UTF_8).use { zip ->
            writeZipEntry(zip, "[Content_Types].xml", contentTypesXml())
            writeZipEntry(zip, "_rels/.rels", rootRelsXml())
            writeZipEntry(zip, "word/_rels/document.xml.rels", documentRelsXml())
            writeZipEntry(zip, "word/styles.xml", stylesXml())
            writeZipEntry(zip, "word/document.xml", buildDocumentXml(data))
        }
    }

    private fun writeZipEntry(zip: ZipOutputStream, path: String, content: String) {
        zip.putNextEntry(ZipEntry(path))
        zip.write(content.toByteArray(StandardCharsets.UTF_8))
        zip.closeEntry()
    }

    internal fun buildDocumentXml(data: PlanejamentoDocumentoData): String {
        val sb = StringBuilder(16384)
        sb.append("""<?xml version="1.0" encoding="UTF-8" standalone="yes"?>""")
        sb.append(
            """<w:document xmlns:w="http://schemas.openxmlformats.org/wordprocessingml/2006/main" xmlns:r="http://schemas.openxmlformats.org/officeDocument/2006/relationships">"""
        )
        sb.append("<w:body>")

        // Título centralizado
        sb.append(
            paragraph(
                runs = listOf(RunSpec("Planejamento Mensal", bold = true, sizeHalfPts = 32, colorHex = COLOR_TEAL)),
                align = "center",
                spaceAfter = 140
            )
        )

        // Metadados do cabeçalho
        val escola = data.unidadeEscolar.ifBlank { "________________________________________" }
        val professor = data.professor.ifBlank { "________________________________________" }
        val bimestresStr = if (data.bimestres.isEmpty()) {
            "Não informado"
        } else {
            data.bimestres.sortedBy { it.numero }.joinToString(", ") { it.label }
        }

        sb.append(
            paragraph(
                runs = listOf(
                    RunSpec("Unidade Escolar: ", bold = true, sizeHalfPts = 21),
                    RunSpec(escola, bold = false, sizeHalfPts = 21)
                ),
                spaceAfter = 60
            )
        )
        sb.append(
            paragraph(
                runs = listOf(
                    RunSpec("Professor(a) / Agentes Educacionais: ", bold = true, sizeHalfPts = 21),
                    RunSpec(professor, bold = false, sizeHalfPts = 21)
                ),
                spaceAfter = 60
            )
        )
        sb.append(
            paragraph(
                runs = listOf(
                    RunSpec("Mês: ", bold = true, sizeHalfPts = 21),
                    RunSpec("${data.mes.label} / ${data.anoCorrente}     ", bold = false, sizeHalfPts = 21),
                    RunSpec("Bimestre(s): ", bold = true, sizeHalfPts = 21),
                    RunSpec(bimestresStr, bold = false, sizeHalfPts = 21)
                ),
                spaceAfter = 140
            )
        )

        // Tabela principal de 6 colunas
        sb.append("<w:tbl>")
        sb.append(tablePropertiesXml())
        sb.append("<w:tblGrid>")
        COL_WIDTHS.forEach { w -> sb.append("""<w:gridCol w:w="$w"/>""") }
        sb.append("</w:tblGrid>")

        // Linha 1: Banner Ano/Turma (colspan = 6, fundo verde-petróleo, texto branco)
        val turmaTexto = "Ano/Turma: ${data.turma.label}   |   ${data.mes.label} de ${data.anoCorrente} ($bimestresStr)"
        sb.append("<w:tr>")
        sb.append("""<w:trPr><w:cantSplit/><w:tblHeader/></w:trPr>""")
        sb.append(
            tableCell(
                widthTwips = COL_WIDTHS.sum(),
                gridSpan = 6,
                shadingHex = COLOR_TEAL,
                paragraphs = listOf(
                    paragraph(
                        runs = listOf(RunSpec(turmaTexto, bold = true, sizeHalfPts = 22, colorHex = "FFFFFF")),
                        align = "center",
                        spaceAfter = 40
                    )
                )
            )
        )
        sb.append("</w:tr>")

        // Linha 2: Cabeçalho das 6 colunas
        val headers = listOf(
            "Unidade Temática/\nObjeto de Conhecimento",
            "Habilidades",
            "Estratégias Metodológicas",
            "Recursos",
            "Avaliação",
            "Adaptação/ flexibilização curricular"
        )
        sb.append("<w:tr>")
        sb.append("""<w:trPr><w:cantSplit/><w:tblHeader/></w:trPr>""")
        headers.forEachIndexed { idx, title ->
            sb.append(
                tableCell(
                    widthTwips = COL_WIDTHS[idx],
                    shadingHex = COLOR_HEADER_BG,
                    paragraphs = multiLineParagraphs(
                        text = title,
                        bold = true,
                        sizeHalfPts = 19,
                        align = "center",
                        colorHex = COLOR_TEAL
                    )
                )
            )
        }
        sb.append("</w:tr>")

        // Linhas dos Componentes Curriculares
        data.linhasComponentes.forEach { linha ->
            sb.append(buildComponentRowXml(linha, shadingHex = null))
        }

        // Linha das Partes Diversificadas (logo abaixo dos componentes curriculares)
        data.linhaPartesDiversificadas?.let { divLinha ->
            sb.append(buildComponentRowXml(divLinha, shadingHex = COLOR_DIVERSIFICADAS_BG))
        }

        // Linha final de Observações (colspan = 6)
        val obsContent = data.observacoes.ifBlank { " " }
        sb.append("<w:tr>")
        sb.append("""<w:trPr><w:cantSplit/></w:trPr>""")
        sb.append(
            tableCell(
                widthTwips = COL_WIDTHS.sum(),
                gridSpan = 6,
                shadingHex = null,
                paragraphs = listOf(
                    paragraph(
                        runs = listOf(RunSpec("Observações:", bold = true, sizeHalfPts = 20, colorHex = COLOR_TEAL)),
                        spaceAfter = 40
                    )
                ) + multiLineParagraphs(obsContent, bold = false, sizeHalfPts = 19)
            )
        )
        sb.append("</w:tr>")

        sb.append("</w:tbl>")

        // Configuração da página em paisagem A4
        sb.append(
            """<w:sectPr>
                <w:pgSz w:w="16838" w:h="11906" w:orient="landscape"/>
                <w:pgMar w:top="720" w:right="720" w:bottom="720" w:left="720" w:header="400" w:footer="400" w:gutter="0"/>
            </w:sectPr>"""
        )

        sb.append("</w:body></w:document>")
        return sb.toString()
    }

    private fun buildComponentRowXml(linha: PlanejamentoLinhaDoc, shadingHex: String?): String {
        val sb = StringBuilder()
        sb.append("<w:tr>")
        sb.append("""<w:trPr><w:cantSplit/></w:trPr>""")

        // Coluna 1: Título do Componente + Unidade Temática / Objeto de Conhecimento
        val col1Paragraphs = buildList {
            add(
                paragraph(
                    runs = listOf(RunSpec(linha.tituloLinha, bold = true, sizeHalfPts = 20, colorHex = COLOR_TEAL)),
                    spaceAfter = 80
                )
            )
            addAll(multiLineParagraphs(linha.unidadeTematicaObjeto, bold = false, sizeHalfPts = 18))
        }
        sb.append(tableCell(COL_WIDTHS[0], shadingHex = shadingHex, paragraphs = col1Paragraphs))

        // Coluna 2: Habilidades
        sb.append(
            tableCell(
                widthTwips = COL_WIDTHS[1],
                shadingHex = shadingHex,
                paragraphs = multiLineParagraphs(linha.habilidades, bold = false, sizeHalfPts = 18)
            )
        )

        // Coluna 3: Estratégias Metodológicas / Gêneros Textuais (LP)
        sb.append(
            tableCell(
                widthTwips = COL_WIDTHS[2],
                shadingHex = shadingHex,
                paragraphs = multiLineParagraphs(linha.coluna3EstrategiasOuGeneros, bold = false, sizeHalfPts = 18)
            )
        )

        // Coluna 4: Recursos
        sb.append(
            tableCell(
                widthTwips = COL_WIDTHS[3],
                shadingHex = shadingHex,
                paragraphs = multiLineParagraphs(linha.recursos, bold = false, sizeHalfPts = 18)
            )
        )

        // Coluna 5: Avaliação
        sb.append(
            tableCell(
                widthTwips = COL_WIDTHS[4],
                shadingHex = shadingHex,
                paragraphs = multiLineParagraphs(linha.avaliacao, bold = false, sizeHalfPts = 18)
            )
        )

        // Coluna 6: Adaptação / Flexibilização Curricular (Inclusão)
        sb.append(
            tableCell(
                widthTwips = COL_WIDTHS[5],
                shadingHex = shadingHex,
                paragraphs = multiLineParagraphs(linha.adaptacaoInclusao, bold = false, sizeHalfPts = 18)
            )
        )

        sb.append("</w:tr>")
        return sb.toString()
    }

    private fun tablePropertiesXml(): String = """
        <w:tblPr>
            <w:tblW w:w="15398" w:type="dxa"/>
            <w:tblLayout w:type="fixed"/>
            <w:tblBorders>
                <w:top w:val="single" w:sz="6" w:space="0" w:color="$COLOR_BORDER"/>
                <w:left w:val="single" w:sz="6" w:space="0" w:color="$COLOR_BORDER"/>
                <w:bottom w:val="single" w:sz="6" w:space="0" w:color="$COLOR_BORDER"/>
                <w:right w:val="single" w:sz="6" w:space="0" w:color="$COLOR_BORDER"/>
                <w:insideH w:val="single" w:sz="4" w:space="0" w:color="$COLOR_BORDER"/>
                <w:insideV w:val="single" w:sz="4" w:space="0" w:color="$COLOR_BORDER"/>
            </w:tblBorders>
            <w:tblCellMar>
                <w:top w:w="80" w:type="dxa"/>
                <w:left w:w="100" w:type="dxa"/>
                <w:bottom w:w="80" w:type="dxa"/>
                <w:right w:w="100" w:type="dxa"/>
            </w:tblCellMar>
        </w:tblPr>
    """.trimIndent()

    private fun tableCell(
        widthTwips: Int,
        gridSpan: Int = 1,
        shadingHex: String?,
        paragraphs: List<String>
    ): String {
        val sb = StringBuilder()
        sb.append("<w:tc><w:tcPr>")
        sb.append("""<w:tcW w:w="$widthTwips" w:type="dxa"/>""")
        if (gridSpan > 1) {
            sb.append("""<w:gridSpan w:val="$gridSpan"/>""")
        }
        if (shadingHex != null) {
            sb.append("""<w:shd w:val="clear" w:color="auto" w:fill="$shadingHex"/>""")
        }
        sb.append("""<w:vAlign w:val="top"/>""")
        sb.append("</w:tcPr>")
        if (paragraphs.isEmpty()) {
            sb.append("<w:p/>")
        } else {
            paragraphs.forEach { sb.append(it) }
        }
        sb.append("</w:tc>")
        return sb.toString()
    }

    private data class RunSpec(
        val text: String,
        val bold: Boolean = false,
        val sizeHalfPts: Int = 20,
        val colorHex: String = COLOR_TEXT
    )

    private fun multiLineParagraphs(
        text: String,
        bold: Boolean = false,
        sizeHalfPts: Int = 18,
        align: String = "left",
        colorHex: String = COLOR_TEXT
    ): List<String> {
        val lines = text.split("\n").ifEmpty { listOf("") }
        return lines.map { line ->
            val isSubHeader = line.startsWith("•") || line.startsWith("Gêneros") || line.startsWith("Produção de Texto:")
            paragraph(
                runs = listOf(
                    RunSpec(
                        text = line.ifEmpty { " " },
                        bold = bold || isSubHeader && line.endsWith(":"),
                        sizeHalfPts = sizeHalfPts,
                        colorHex = colorHex
                    )
                ),
                align = align,
                spaceAfter = 50
            )
        }
    }

    private fun paragraph(
        runs: List<RunSpec>,
        align: String = "left",
        spaceAfter: Int = 40
    ): String {
        val sb = StringBuilder()
        sb.append("<w:p><w:pPr>")
        sb.append("""<w:spacing w:before="0" w:after="$spaceAfter" w:line="240" w:lineRule="auto"/>""")
        if (align != "left") {
            sb.append("""<w:jc w:val="$align"/>""")
        }
        sb.append("</w:pPr>")
        runs.forEach { run ->
            sb.append("<w:r><w:rPr>")
            sb.append("""<w:rFonts w:ascii="Calibri" w:hAnsi="Calibri" w:cs="Calibri"/>""")
            if (run.bold) sb.append("<w:b/>")
            sb.append("""<w:color w:val="${run.colorHex}"/>""")
            sb.append("""<w:sz w:val="${run.sizeHalfPts}"/><w:szCs w:val="${run.sizeHalfPts}"/>""")
            sb.append("</w:rPr>")
            sb.append("""<w:t xml:space="preserve">${escapeXml(run.text)}</w:t>""")
            sb.append("</w:r>")
        }
        sb.append("</w:p>")
        return sb.toString()
    }

    private fun escapeXml(input: String): String = buildString(input.length) {
        for (ch in input) {
            when (ch) {
                '&' -> append("&amp;")
                '<' -> append("&lt;")
                '>' -> append("&gt;")
                '"' -> append("&quot;")
                '\'' -> append("&apos;")
                else -> append(ch)
            }
        }
    }

    private fun contentTypesXml(): String = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<Types xmlns="http://schemas.openxmlformats.org/package/2006/content-types">
    <Default Extension="rels" ContentType="application/vnd.openxmlformats-package.relationships+xml"/>
    <Default Extension="xml" ContentType="application/xml"/>
    <Override PartName="/word/document.xml" ContentType="application/vnd.openxmlformats-officedocument.wordprocessingml.document.main+xml"/>
    <Override PartName="/word/styles.xml" ContentType="application/vnd.openxmlformats-officedocument.wordprocessingml.styles+xml"/>
</Types>"""

    private fun rootRelsXml(): String = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships">
    <Relationship Id="rId1" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument" Target="word/document.xml"/>
</Relationships>"""

    private fun documentRelsXml(): String = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships">
    <Relationship Id="rId1" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/styles" Target="styles.xml"/>
</Relationships>"""

    private fun stylesXml(): String = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<w:styles xmlns:w="http://schemas.openxmlformats.org/wordprocessingml/2006/main">
    <w:docDefaults>
        <w:rPrDefault>
            <w:rPr>
                <w:rFonts w:ascii="Calibri" w:hAnsi="Calibri" w:cs="Calibri"/>
                <w:sz w:val="20"/>
                <w:szCs w:val="20"/>
                <w:lang w:val="pt-BR"/>
            </w:rPr>
        </w:rPrDefault>
    </w:docDefaults>
    <w:style w:type="paragraph" w:default="1" w:styleId="Normal">
        <w:name w:val="Normal"/>
    </w:style>
</w:styles>"""
}
