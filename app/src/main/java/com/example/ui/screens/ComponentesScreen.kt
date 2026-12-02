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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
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
import com.example.data.CurriculumCatalog
import com.example.model.ComponenteCurricular
import com.example.model.ComponenteCurricular.LINGUA_PORTUGUESA
import com.example.ui.PlannerUiState
import com.example.ui.components.CustomEntryRow
import com.example.ui.components.QuickFilterActionChip
import com.example.ui.components.SkillSelectableCard

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun ComponentesScreen(
    uiState: PlannerUiState,
    onSelectComponenteTab: (ComponenteCurricular) -> Unit,
    onSetLpSubTab: (Int) -> Unit,
    onUpdateSearchQuery: (String) -> Unit,
    onToggleSkill: (ComponenteCurricular, String) -> Unit,
    onSelectAllVisible: (ComponenteCurricular, List<String>) -> Unit,
    onClearSelection: (ComponenteCurricular, List<String>?) -> Unit,
    onToggleGeneroLp: (String) -> Unit,
    onAddCustomGeneroLp: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val activeComp = uiState.activeComponenteTab
    val orderedComponents = remember {
        listOf(
            ComponenteCurricular.LINGUA_PORTUGUESA,
            ComponenteCurricular.MATEMATICA,
            ComponenteCurricular.CIENCIAS,
            ComponenteCurricular.HISTORIA,
            ComponenteCurricular.GEOGRAFIA
        )
    }
    val selectedTabIndex = orderedComponents.indexOf(activeComp).coerceAtLeast(0)

    val rawComponentSkills = remember(uiState.turma, uiState.selectedBimestres, activeComp) {
        CurriculumCatalog.skillsFor(uiState.turma, uiState.selectedBimestres, activeComp)
    }

    val scopedSkills = remember(rawComponentSkills, activeComp, uiState.lpSubTab) {
        if (activeComp == LINGUA_PORTUGUESA && uiState.lpSubTab == 1) {
            rawComponentSkills.filter { it.isProducaoTexto }
        } else if (activeComp == LINGUA_PORTUGUESA && uiState.lpSubTab == 0) {
            rawComponentSkills.filter { !it.isProducaoTexto }
        } else {
            rawComponentSkills
        }
    }

    val filteredSkills = remember(scopedSkills, uiState.skillSearchQuery) {
        val q = uiState.skillSearchQuery.trim()
        if (q.isEmpty()) {
            scopedSkills
        } else {
            scopedSkills.filter {
                it.codigo.contains(q, ignoreCase = true) ||
                    it.descricao.contains(q, ignoreCase = true) ||
                    it.unidadeTematica.contains(q, ignoreCase = true) ||
                    it.objetoConhecimento.contains(q, ignoreCase = true)
            }
        }
    }

    val selectedCodes = uiState.selectedSkills[activeComp].orEmpty()
    var customGeneroInput by rememberSaveable { mutableStateOf("") }
    var showOutrosGeneroInput by rememberSaveable { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxSize()) {
        PrimaryScrollableTabRow(
            selectedTabIndex = selectedTabIndex,
            edgePadding = 12.dp,
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            orderedComponents.forEach { comp ->
                val count = uiState.selectedSkills[comp]?.size ?: 0
                Tab(
                    selected = comp == activeComp,
                    onClick = { onSelectComponenteTab(comp) },
                    text = {
                        BadgedBox(
                            badge = {
                                if (count > 0) {
                                    Badge { Text(count.toString()) }
                                }
                            }
                        ) {
                            Text(
                                text = comp.displayName,
                                modifier = Modifier.padding(end = if (count > 0) 10.dp else 0.dp)
                            )
                        }
                    },
                    modifier = Modifier.testTag("comp_tab_${comp.name}")
                )
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (activeComp == LINGUA_PORTUGUESA) {
                item(key = "lp_generos_card") {
                    ElevatedCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 760.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.elevatedCardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        )
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.AutoStories,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.secondary
                                )
                                Column {
                                    Text(
                                        text = stringResource(R.string.lp_generos_title),
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = stringResource(R.string.lp_generos_subtitle),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                uiState.allAvailableGenerosLp.forEach { genero ->
                                    val selected = genero in uiState.selectedGenerosLp
                                    FilterChip(
                                        selected = selected,
                                        onClick = { onToggleGeneroLp(genero) },
                                        label = { Text(genero) },
                                        leadingIcon = if (selected) {
                                            {
                                                Icon(
                                                    Icons.Filled.Check,
                                                    contentDescription = null,
                                                    modifier = Modifier.size(16.dp)
                                                )
                                            }
                                        } else null,
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                                            selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer
                                        ),
                                        modifier = Modifier.testTag("genero_chip_$genero")
                                    )
                                }
                                FilterChip(
                                    selected = showOutrosGeneroInput,
                                    onClick = { showOutrosGeneroInput = !showOutrosGeneroInput },
                                    label = { Text("Outros (+)") },
                                    modifier = Modifier.testTag("genero_outros_chip")
                                )
                            }
                            if (showOutrosGeneroInput) {
                                Spacer(modifier = Modifier.height(10.dp))
                                CustomEntryRow(
                                    value = customGeneroInput,
                                    onValueChange = { customGeneroInput = it },
                                    placeholder = stringResource(R.string.lp_outro_genero_hint),
                                    onAdd = {
                                        onAddCustomGeneroLp(customGeneroInput)
                                        customGeneroInput = ""
                                    },
                                    testTagPrefix = "custom_genero"
                                )
                            }
                        }
                    }
                }

                item(key = "lp_subtabs") {
                    SingleChoiceSegmentedButtonRow(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 760.dp)
                    ) {
                        val ptCount = rawComponentSkills.count { it.isProducaoTexto && it.codigo in selectedCodes }
                        val genCount = rawComponentSkills.count { !it.isProducaoTexto && it.codigo in selectedCodes }
                        SegmentedButton(
                            selected = uiState.lpSubTab == 0,
                            onClick = { onSetLpSubTab(0) },
                            shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                            icon = { Icon(Icons.AutoMirrored.Filled.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp)) },
                            modifier = Modifier.testTag("lp_tab_gerais")
                        ) {
                            Text("Demais Habilidades ($genCount)")
                        }
                        SegmentedButton(
                            selected = uiState.lpSubTab == 1,
                            onClick = { onSetLpSubTab(1) },
                            shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                            icon = { Icon(Icons.Filled.Create, contentDescription = null, modifier = Modifier.size(18.dp)) },
                            modifier = Modifier.testTag("lp_tab_producao_texto")
                        ) {
                            Text("Produção de Texto ($ptCount)")
                        }
                    }
                }

                if (uiState.lpSubTab == 1) {
                    item(key = "lp_producao_banner") {
                        Surface(
                            color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 760.dp)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = "PRODUÇÃO DE TEXTO",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = stringResource(R.string.lp_producao_texto_subtitle),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer
                                )
                            }
                        }
                    }
                }
            }

            item(key = "skills_toolbar") {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 760.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = uiState.skillSearchQuery,
                        onValueChange = onUpdateSearchQuery,
                        placeholder = { Text(stringResource(R.string.search_habilidades_hint)) },
                        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                        trailingIcon = {
                            if (uiState.skillSearchQuery.isNotEmpty()) {
                                IconButton(onClick = { onUpdateSearchQuery("") }) {
                                    Icon(
                                        Icons.Filled.Close,
                                        contentDescription = stringResource(R.string.cd_remove_item)
                                    )
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("habilidades_search_input")
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${filteredSkills.size} habilidades disponíveis",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            QuickFilterActionChip(
                                label = stringResource(R.string.select_all_visible),
                                onClick = {
                                    onSelectAllVisible(activeComp, filteredSkills.map { it.codigo })
                                },
                                testTag = "select_all_visible_btn"
                            )
                            QuickFilterActionChip(
                                label = stringResource(R.string.clear_selection),
                                onClick = {
                                    onClearSelection(
                                        activeComp,
                                        if (activeComp == LINGUA_PORTUGUESA) scopedSkills.map { it.codigo } else null
                                    )
                                },
                                testTag = "clear_visible_btn"
                            )
                        }
                    }
                }
            }

            if (filteredSkills.isEmpty()) {
                item(key = "empty_skills") {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 760.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.empty_habilidades_msg),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(20.dp)
                        )
                    }
                }
            } else {
                items(
                    items = filteredSkills,
                    key = { "${activeComp.name}_${uiState.lpSubTab}_${it.codigo}" }
                ) { hab ->
                    SkillSelectableCard(
                        habilidade = hab,
                        selected = hab.codigo in selectedCodes,
                        onToggle = { onToggleSkill(activeComp, hab.codigo) },
                        modifier = Modifier.widthIn(max = 760.dp)
                    )
                }
            }
        }
    }
}
