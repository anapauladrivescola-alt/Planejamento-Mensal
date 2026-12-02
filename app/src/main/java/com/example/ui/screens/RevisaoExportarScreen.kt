package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.ComponenteCurricular
import com.example.model.PlanejamentoDocumentoData
import com.example.ui.PlannerUiState

@Composable
fun RevisaoExportarScreen(
    uiState: PlannerUiState,
    documentoPreview: PlanejamentoDocumentoData,
    onUpdateEstrategia: (ComponenteCurricular, String) -> Unit,
    onUpdateAdaptacaoInclusao: (ComponenteCurricular, String) -> Unit,
    onRegenerateInclusao: (ComponenteCurricular) -> Unit,
    onUpdateAdaptacaoDiversificadas: (String) -> Unit,
    onSaveDocxClick: () -> Unit,
    onShareDocxClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val docComponents = remember { ComponenteCurricular.docOrder }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item(key = "export_header_card") {
            ElevatedCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 760.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Description,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = stringResource(R.string.export_summary_title),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = stringResource(R.string.export_preview_subtitle),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Ano/Turma: ${documentoPreview.turma.label} • ${documentoPreview.mes.label}/${documentoPreview.anoCorrente}",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Bimestre(s): ${documentoPreview.bimestres.joinToString(", ") { it.label }}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    if (documentoPreview.unidadeEscolar.isNotBlank()) {
                        Text(
                            text = "Unidade Escolar: ${documentoPreview.unidadeEscolar}",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    if (documentoPreview.professor.isNotBlank()) {
                        Text(
                            text = "Professor(a): ${documentoPreview.professor}",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = onSaveDocxClick,
                            enabled = !uiState.isExporting,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("save_docx_button")
                        ) {
                            if (uiState.isExporting) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(18.dp),
                                    strokeWidth = 2.dp,
                                    color = MaterialTheme.colorScheme.onPrimary
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Filled.Save,
                                    contentDescription = stringResource(R.string.cd_export_word),
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(stringResource(R.string.btn_save_docx))
                        }

                        OutlinedButton(
                            onClick = onShareDocxClick,
                            enabled = !uiState.isExporting,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("share_docx_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Share,
                                contentDescription = stringResource(R.string.cd_share_word),
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(stringResource(R.string.btn_share_docx))
                        }
                    }
                }
            }
        }

        items(
            items = docComponents.zip(documentoPreview.linhasComponentes),
            key = { (comp, _) -> "review_${comp.name}" }
        ) { (comp, linha) ->
            ElevatedCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 760.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.primary,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = linha.tituloLinha,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onPrimary,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }

                    PreviewField(
                        title = "Unidade Temática / Objeto de Conhecimento",
                        body = linha.unidadeTematicaObjeto
                    )
                    PreviewField(
                        title = "Habilidades",
                        body = linha.habilidades
                    )

                    if (comp == ComponenteCurricular.LINGUA_PORTUGUESA) {
                        PreviewField(
                            title = "Gêneros Textuais do Mês (Coluna 3)",
                            body = linha.coluna3EstrategiasOuGeneros
                        )
                    } else {
                        OutlinedTextField(
                            value = uiState.estrategiasPersonalizadas[comp] ?: "",
                            onValueChange = { onUpdateEstrategia(comp, it) },
                            label = { Text("Estratégias Metodológicas (opcional)") },
                            placeholder = { Text(linha.coluna3EstrategiasOuGeneros) },
                            minLines = 2,
                            maxLines = 4,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("estrategia_input_${comp.name}")
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            PreviewField(title = "Recursos", body = linha.recursos)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            PreviewField(title = "Avaliação", body = linha.avaliacao)
                        }
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.AccessibilityNew,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = stringResource(R.string.inclusao_section_title),
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.secondary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        IconButton(
                            onClick = { onRegenerateInclusao(comp) },
                            modifier = Modifier.testTag("regen_inclusao_${comp.name}")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Refresh,
                                contentDescription = stringResource(R.string.inclusao_regenerate_btn)
                            )
                        }
                    }

                    OutlinedTextField(
                        value = uiState.adaptacoesInclusao[comp] ?: linha.adaptacaoInclusao,
                        onValueChange = { onUpdateAdaptacaoInclusao(comp, it) },
                        minLines = 3,
                        maxLines = 6,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("inclusao_input_${comp.name}")
                    )
                }
            }
        }

        documentoPreview.linhaPartesDiversificadas?.let { divLinha ->
            item(key = "review_diversificadas") {
                ElevatedCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 760.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.elevatedCardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.secondary,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = divLinha.tituloLinha,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSecondary,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                        PreviewField(title = "Eixos Selecionados", body = divLinha.unidadeTematicaObjeto)
                        PreviewField(title = "Habilidades Articuladas", body = divLinha.habilidades)
                        OutlinedTextField(
                            value = uiState.adaptacaoDiversificadas.ifBlank { divLinha.adaptacaoInclusao },
                            onValueChange = onUpdateAdaptacaoDiversificadas,
                            label = { Text(stringResource(R.string.inclusao_section_title)) },
                            minLines = 2,
                            maxLines = 5,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("inclusao_diversificadas_input")
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PreviewField(
    title: String,
    body: String
) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = body,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
