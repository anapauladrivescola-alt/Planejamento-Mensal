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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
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
import com.example.data.CurriculumCatalog
import com.example.model.ParteDiversificada
import com.example.ui.PlannerUiState
import com.example.ui.components.QuickFilterActionChip
import com.example.ui.components.SkillSelectableCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PartesDiversificadasScreen(
    uiState: PlannerUiState,
    onSelectDiversificadaTab: (ParteDiversificada) -> Unit,
    onToggleDiversificadaSkill: (ParteDiversificada, String) -> Unit,
    onSelectAllFor: (ParteDiversificada) -> Unit,
    onClearFor: (ParteDiversificada) -> Unit,
    modifier: Modifier = Modifier
) {
    val activeParte = uiState.activeDiversificadaTab
    val selectedTabIndex = ParteDiversificada.entries.indexOf(activeParte).coerceAtLeast(0)

    val matchingSkills = remember(uiState.turma, uiState.selectedBimestres, activeParte) {
        CurriculumCatalog.diversificadasSkillsFor(uiState.turma, uiState.selectedBimestres, activeParte)
    }
    val selectedCodes = uiState.selectedDiversificadas[activeParte].orEmpty()

    Column(modifier = modifier.fillMaxSize()) {
        PrimaryScrollableTabRow(
            selectedTabIndex = selectedTabIndex,
            edgePadding = 12.dp,
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            ParteDiversificada.entries.forEach { parte ->
                val count = uiState.selectedDiversificadas[parte]?.size ?: 0
                Tab(
                    selected = parte == activeParte,
                    onClick = { onSelectDiversificadaTab(parte) },
                    text = {
                        BadgedBox(
                            badge = {
                                if (count > 0) {
                                    Badge { Text(count.toString()) }
                                }
                            }
                        ) {
                            Text(
                                text = parte.shortTitle,
                                modifier = Modifier.padding(end = if (count > 0) 10.dp else 0.dp)
                            )
                        }
                    },
                    modifier = Modifier.testTag("div_tab_${parte.name}")
                )
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item(key = "div_header") {
                ElevatedCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 760.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.elevatedCardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = activeParte.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = activeParte.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = stringResource(R.string.diversificadas_intro),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${matchingSkills.size} habilidades articuladas",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                QuickFilterActionChip(
                                    label = stringResource(R.string.select_all_visible),
                                    onClick = { onSelectAllFor(activeParte) },
                                    testTag = "div_select_all_btn"
                                )
                                QuickFilterActionChip(
                                    label = stringResource(R.string.clear_selection),
                                    onClick = { onClearFor(activeParte) },
                                    testTag = "div_clear_btn"
                                )
                            }
                        }
                    }
                }
            }

            if (matchingSkills.isEmpty()) {
                item(key = "div_empty") {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 760.dp)
                    ) {
                        Text(
                            text = "Nenhuma habilidade mapeada para este eixo no ano/bimestre selecionado.",
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(20.dp)
                        )
                    }
                }
            } else {
                items(
                    items = matchingSkills,
                    key = { "${activeParte.name}_${it.codigo}" }
                ) { hab ->
                    SkillSelectableCard(
                        habilidade = hab,
                        selected = hab.codigo in selectedCodes,
                        onToggle = { onToggleDiversificadaSkill(activeParte, hab.codigo) },
                        showComponenteBadge = true,
                        modifier = Modifier.widthIn(max = 760.dp)
                    )
                }
            }
        }
    }
}
