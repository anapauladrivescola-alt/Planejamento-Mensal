package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AssignmentTurnedIn
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.AvaliacaoTipoFiltro
import com.example.model.ComponenteCurricular
import com.example.ui.PlannerUiState
import com.example.ui.components.CustomEntryRow

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RecursosAvaliacaoScreen(
    uiState: PlannerUiState,
    onSetActiveTab: (Int) -> Unit,
    onSelectTargetComponente: (ComponenteCurricular) -> Unit,
    onToggleRecurso: (String) -> Unit,
    onApplyRecursosToAll: () -> Unit,
    onAddCustomRecurso: (String) -> Unit,
    onSetAvaliacaoFilterTipo: (AvaliacaoTipoFiltro) -> Unit,
    onSetSomenteIndicadas: (Boolean) -> Unit,
    onToggleAvaliacao: (String) -> Unit,
    onApplyAvaliacoesToAll: () -> Unit,
    onAddCustomAvaliacao: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var customRecursoInput by rememberSaveable { mutableStateOf("") }
    var customAvaliacaoInput by rememberSaveable { mutableStateOf("") }
    var showOutrosRecurso by rememberSaveable { mutableStateOf(false) }
    var showOutrosAvaliacao by rememberSaveable { mutableStateOf(false) }

    val targetComp = uiState.targetComponenteConfig
    val selectedRecursosForTarget = uiState.selectedRecursos[targetComp].orEmpty()
    val selectedAvaliacoesForTarget = uiState.selectedAvaliacoes[targetComp].orEmpty()
    val filteredAvaliacoes = remember(
        uiState.allAvaliacaoOptions,
        uiState.avaliacaoFilterTipo,
        uiState.somenteAvaliacoesIndicadas,
        uiState.targetComponenteConfig,
        uiState.turma
    ) {
        uiState.filteredAvaliacoes()
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item(key = "rec_eval_subtabs") {
            SingleChoiceSegmentedButtonRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 760.dp)
            ) {
                SegmentedButton(
                    selected = uiState.activeRecursoAvaliacaoTab == 0,
                    onClick = { onSetActiveTab(0) },
                    shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                    icon = { Icon(Icons.Filled.Build, contentDescription = null, modifier = Modifier.size(18.dp)) },
                    modifier = Modifier.testTag("tab_recursos")
                ) {
                    Text(stringResource(R.string.tab_recursos))
                }
                SegmentedButton(
                    selected = uiState.activeRecursoAvaliacaoTab == 1,
                    onClick = { onSetActiveTab(1) },
                    shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                    icon = { Icon(Icons.Filled.AssignmentTurnedIn, contentDescription = null, modifier = Modifier.size(18.dp)) },
                    modifier = Modifier.testTag("tab_avaliacao")
                ) {
                    Text(stringResource(R.string.tab_avaliacao))
                }
            }
        }

        item(key = "target_component_selector") {
            ElevatedCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 760.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = stringResource(R.string.target_component_label),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        ComponenteCurricular.docOrder.forEach { comp ->
                            val isSelected = comp == targetComp
                            val count = if (uiState.activeRecursoAvaliacaoTab == 0) {
                                uiState.selectedRecursos[comp]?.size ?: 0
                            } else {
                                uiState.selectedAvaliacoes[comp]?.size ?: 0
                            }
                            FilterChip(
                                selected = isSelected,
                                onClick = { onSelectTargetComponente(comp) },
                                label = { Text("${comp.displayName} ($count)") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier.testTag("target_comp_chip_${comp.name}")
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedButton(
                        onClick = {
                            if (uiState.activeRecursoAvaliacaoTab == 0) {
                                onApplyRecursosToAll()
                            } else {
                                onApplyAvaliacoesToAll()
                            }
                        },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.testTag("apply_to_all_btn")
                    ) {
                        Icon(Icons.Filled.DoneAll, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(stringResource(R.string.apply_to_all_components))
                    }
                }
            }
        }

        if (uiState.activeRecursoAvaliacaoTab == 0) {
            // ==================== ABA RECURSOS ====================
            item(key = "recursos_card") {
                ElevatedCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 760.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Recursos para ${targetComp.displayName}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            uiState.allAvailableRecursos.forEach { recurso ->
                                val selected = recurso in selectedRecursosForTarget
                                FilterChip(
                                    selected = selected,
                                    onClick = { onToggleRecurso(recurso) },
                                    label = { Text(recurso) },
                                    leadingIcon = if (selected) {
                                        { Icon(Icons.Filled.Check, contentDescription = null, modifier = Modifier.size(16.dp)) }
                                    } else null,
                                    modifier = Modifier.testTag("recurso_chip_$recurso")
                                )
                            }
                            FilterChip(
                                selected = showOutrosRecurso,
                                onClick = { showOutrosRecurso = !showOutrosRecurso },
                                label = { Text("Outros (+)") },
                                modifier = Modifier.testTag("recurso_outros_chip")
                            )
                        }
                        if (showOutrosRecurso) {
                            Spacer(modifier = Modifier.height(12.dp))
                            CustomEntryRow(
                                value = customRecursoInput,
                                onValueChange = { customRecursoInput = it },
                                placeholder = stringResource(R.string.custom_recurso_hint),
                                onAdd = {
                                    onAddCustomRecurso(customRecursoInput)
                                    customRecursoInput = ""
                                },
                                testTagPrefix = "custom_recurso"
                            )
                        }
                    }
                }
            }
        } else {
            // ==================== ABA AVALIAÇÃO ====================
            item(key = "avaliacao_card") {
                ElevatedCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 760.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.FilterList,
                                contentDescription = stringResource(R.string.cd_filter_icon),
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = stringResource(R.string.avaliacao_filter_label),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            AvaliacaoTipoFiltro.entries.forEach { filtro ->
                                FilterChip(
                                    selected = uiState.avaliacaoFilterTipo == filtro,
                                    onClick = { onSetAvaliacaoFilterTipo(filtro) },
                                    label = { Text(filtro.label) },
                                    modifier = Modifier.testTag("eval_filter_${filtro.name}")
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Mostrar somente indicadas para ${targetComp.displayName} (${uiState.turma.label})",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Switch(
                                checked = uiState.somenteAvaliacoesIndicadas,
                                onCheckedChange = onSetSomenteIndicadas,
                                modifier = Modifier.testTag("eval_indicadas_switch")
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Instrumentos de Avaliação — ${targetComp.displayName}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            filteredAvaliacoes.forEach { option ->
                                val selected = option.nome in selectedAvaliacoesForTarget
                                val isRecommended = targetComp in option.componentesIndicados &&
                                    uiState.turma.ano in option.anosIndicados
                                FilterChip(
                                    selected = selected,
                                    onClick = { onToggleAvaliacao(option.nome) },
                                    label = {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Text(option.nome)
                                            if (option.componentesIndicados.size < ComponenteCurricular.entries.size && isRecommended) {
                                                Surface(
                                                    color = MaterialTheme.colorScheme.tertiaryContainer,
                                                    shape = RoundedCornerShape(4.dp)
                                                ) {
                                                    Text(
                                                        text = "Indicada",
                                                        style = MaterialTheme.typography.labelSmall,
                                                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                                                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                                                    )
                                                }
                                            }
                                        }
                                    },
                                    leadingIcon = if (selected) {
                                        { Icon(Icons.Filled.Check, contentDescription = null, modifier = Modifier.size(16.dp)) }
                                    } else null,
                                    modifier = Modifier.testTag("avaliacao_chip_${option.nome}")
                                )
                            }
                            FilterChip(
                                selected = showOutrosAvaliacao,
                                onClick = { showOutrosAvaliacao = !showOutrosAvaliacao },
                                label = { Text("Outros (+)") },
                                modifier = Modifier.testTag("avaliacao_outros_chip")
                            )
                        }

                        if (showOutrosAvaliacao) {
                            Spacer(modifier = Modifier.height(12.dp))
                            CustomEntryRow(
                                value = customAvaliacaoInput,
                                onValueChange = { customAvaliacaoInput = it },
                                placeholder = stringResource(R.string.custom_avaliacao_hint),
                                onAdd = {
                                    onAddCustomAvaliacao(customAvaliacaoInput)
                                    customAvaliacaoInput = ""
                                },
                                testTagPrefix = "custom_avaliacao"
                            )
                        }
                    }
                }
            }
        }
    }
}
