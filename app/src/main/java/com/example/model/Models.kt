package com.example.model

enum class TurmaAno(val ano: Int, val label: String) {
    ANO_1(1, "1º ano"),
    ANO_2(2, "2º ano"),
    ANO_3(3, "3º ano"),
    ANO_4(4, "4º ano"),
    ANO_5(5, "5º ano")
}

enum class Bimestre(val numero: Int, val label: String) {
    BIMESTRE_1(1, "1º Bimestre"),
    BIMESTRE_2(2, "2º Bimestre"),
    BIMESTRE_3(3, "3º Bimestre"),
    BIMESTRE_4(4, "4º Bimestre")
}

enum class MesPlanejamento(val numero: Int, val label: String) {
    JANEIRO(1, "Janeiro"),
    FEVEREIRO(2, "Fevereiro"),
    MARCO(3, "Março"),
    ABRIL(4, "Abril"),
    MAIO(5, "Maio"),
    JUNHO(6, "Junho"),
    JULHO(7, "Julho"),
    AGOSTO(8, "Agosto"),
    SETEMBRO(9, "Setembro"),
    OUTUBRO(10, "Outubro"),
    NOVEMBRO(11, "Novembro"),
    DEZEMBRO(12, "Dezembro")
}

enum class ComponenteCurricular(
    val displayName: String,
    val docHeader: String
) {
    LINGUA_PORTUGUESA("Língua Portuguesa", "LÍNGUA PORTUGUESA"),
    MATEMATICA("Matemática", "MATEMÁTICA"),
    CIENCIAS("Ciências", "CIÊNCIAS"),
    HISTORIA("História", "HISTÓRIA"),
    GEOGRAFIA("Geografia", "GEOGRAFIA");

    companion object {
        val docOrder: List<ComponenteCurricular> = listOf(
            LINGUA_PORTUGUESA,
            MATEMATICA,
            GEOGRAFIA,
            HISTORIA,
            CIENCIAS
        )
    }
}

enum class ParteDiversificada(
    val title: String,
    val shortTitle: String,
    val description: String
) {
    CULTURA_DE_PAZ(
        title = "Cultura de Paz",
        shortTitle = "Cultura de Paz",
        description = "Convivência respeitosa, empatia, escuta ativa, diálogo e mediação de conflitos."
    ),
    INOVACAO_TECNOLOGIA(
        title = "Inovação e Tecnologia",
        shortTitle = "Inovação e Tec.",
        description = "Cultura digital, ferramentas tecnológicas, mídias, pesquisa e pensamento investigativo."
    ),
    CULTURA_AFRO_INDIGENA_REGIONAL(
        title = "História e Cultura Afro-brasileira, Indígena e Regional",
        shortTitle = "Afro, Indíg. e Reg.",
        description = "Identidade, diversidade cultural, matrizes africanas, indígenas, migrantes e saberes regionais."
    ),
    EDUCACAO_AMBIENTAL_PATRIMONIAL(
        title = "Educação e Preservação Ambiental/Patrimonial",
        shortTitle = "Ambiental/Patrimonial",
        description = "Sustentabilidade, uso consciente da água e do solo, consumo responsável e patrimônio histórico."
    )
}

enum class AvaliacaoTipoFiltro(val label: String) {
    TODAS("Todas"),
    PROCESSO("Em processo"),
    DIAGNOSTICA("Diagnóstica / Sondagem"),
    INSTITUCIONAL_EXTERNA("Institucional / Externa")
}

data class AvaliacaoOption(
    val nome: String,
    val tipo: AvaliacaoTipoFiltro,
    val componentesIndicados: Set<ComponenteCurricular> = ComponenteCurricular.entries.toSet(),
    val anosIndicados: Set<Int> = setOf(1, 2, 3, 4, 5),
    val isCustom: Boolean = false
)

data class HabilidadeBncc(
    val codigo: String,
    val componente: ComponenteCurricular,
    val unidadeTematica: String,
    val descricao: String,
    val objetoConhecimento: String,
    val isProducaoTexto: Boolean = false,
    val partesDiversificadas: Set<ParteDiversificada> = emptySet()
) {
    val textoCompleto: String
        get() = "($codigo) $descricao"
}

data class PlanejamentoLinhaDoc(
    val tituloLinha: String,
    val unidadeTematicaObjeto: String,
    val habilidades: String,
    val coluna3EstrategiasOuGeneros: String,
    val recursos: String,
    val avaliacao: String,
    val adaptacaoInclusao: String
)

data class PlanejamentoDocumentoData(
    val unidadeEscolar: String,
    val professor: String,
    val mes: MesPlanejamento,
    val anoCorrente: Int,
    val turma: TurmaAno,
    val bimestres: List<Bimestre>,
    val linhasComponentes: List<PlanejamentoLinhaDoc>,
    val linhaPartesDiversificadas: PlanejamentoLinhaDoc?,
    val observacoes: String
)
