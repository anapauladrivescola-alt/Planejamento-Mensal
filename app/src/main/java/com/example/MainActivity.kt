package com.example

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Diversity3
import androidx.compose.material.icons.filled.EditCalendar
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.export.DocxGenerator
import com.example.ui.PlannerStep
import com.example.ui.PlannerViewModel
import com.example.ui.components.PlannerHeroHeader
import com.example.ui.screens.ComponentesScreen
import com.example.ui.screens.DadosGeraisScreen
import com.example.ui.screens.PartesDiversificadasScreen
import com.example.ui.screens.RecursosAvaliacaoScreen
import com.example.ui.screens.RevisaoExportarScreen
import com.example.ui.theme.PlanoMensalTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

private const val DOCX_MIME_TYPE =
    "application/vnd.openxmlformats-officedocument.wordprocessingml.document"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PlanoMensalTheme {
                PlannerApp()
            }
        }
    }
}

@Composable
fun PlannerApp(
    viewModel: PlannerViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    val savedSuccessMsg = stringResource(R.string.docx_saved_success)
    val saveErrorMsg = stringResource(R.string.docx_save_error)

    val createDocxLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument(DOCX_MIME_TYPE)
    ) { uri ->
        if (uri != null) {
            scope.launch {
                val result = runCatching {
                    context.contentResolver.openOutputStream(uri)?.use { stream ->
                        viewModel.exportDocxToStream(stream).getOrThrow()
                    } ?: error("Output stream unavailable")
                }
                if (result.isSuccess) {
                    snackbarHostState.showSnackbar(savedSuccessMsg)
                } else {
                    snackbarHostState.showSnackbar(saveErrorMsg)
                }
            }
        }
    }

    if (uiState.currentStep != PlannerStep.DADOS_GERAIS) {
        BackHandler {
            viewModel.previousStep()
        }
    }

    fun shareGeneratedDocx() {
        scope.launch {
            val result = runCatching {
                val docsDir = File(context.cacheDir, "docs").apply { mkdirs() }
                val targetFile = File(docsDir, viewModel.suggestedFileName())
                val docData = viewModel.buildDocumentoData()
                withContext(Dispatchers.IO) {
                    FileOutputStream(targetFile).use { fos ->
                        DocxGenerator.writeToStream(docData, fos)
                    }
                }
                FileProvider.getUriForFile(
                    context,
                    "${context.packageName}.fileprovider",
                    targetFile
                )
            }
            result.onSuccess { uri ->
                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                    type = DOCX_MIME_TYPE
                    putExtra(Intent.EXTRA_STREAM, uri)
                    putExtra(Intent.EXTRA_SUBJECT, "Planejamento Mensal - ${uiState.turma.label}")
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
                context.startActivity(
                    Intent.createChooser(shareIntent, "Compartilhar Planejamento Word")
                )
            }.onFailure {
                snackbarHostState.showSnackbar(saveErrorMsg)
            }
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWideScreen = maxWidth >= 600.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                if (!isWideScreen) {
                    Column {
                        StepPagerBar(
                            currentStep = uiState.currentStep,
                            onPrevious = viewModel::previousStep,
                            onNext = viewModel::nextStep
                        )
                        NavigationBar {
                            PlannerStep.entries.forEach { step ->
                                NavigationBarItem(
                                    selected = uiState.currentStep == step,
                                    onClick = { viewModel.setStep(step) },
                                    icon = {
                                        Icon(
                                            imageVector = stepIcon(step),
                                            contentDescription = step.label
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = step.label,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    },
                                    modifier = Modifier.testTag("nav_step_${step.name}")
                                )
                            }
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (isWideScreen) {
                    NavigationRail(
                        modifier = Modifier.fillMaxHeight(),
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        PlannerStep.entries.forEach { step ->
                            NavigationRailItem(
                                selected = uiState.currentStep == step,
                                onClick = { viewModel.setStep(step) },
                                icon = {
                                    Icon(
                                        imageVector = stepIcon(step),
                                        contentDescription = step.label
                                    )
                                },
                                label = { Text(step.label, maxLines = 1) },
                                modifier = Modifier.testTag("rail_step_${step.name}")
                            )
                        }
                    }
                }

                Column(modifier = Modifier.weight(1f).fillMaxHeight()) {
                    PlannerHeroHeader(
                        uiState = uiState,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                    )

                    Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                        when (uiState.currentStep) {
                            PlannerStep.DADOS_GERAIS -> DadosGeraisScreen(
                                uiState = uiState,
                                onSelectTurma = viewModel::selectTurma,
                                onSelectMes = viewModel::selectMes,
                                onToggleBimestre = viewModel::toggleBimestre,
                                onUpdateUnidadeEscolar = viewModel::updateUnidadeEscolar,
                                onUpdateProfessor = viewModel::updateProfessor,
                                onUpdateObservacoes = viewModel::updateObservacoes
                            )

                            PlannerStep.COMPONENTES -> ComponentesScreen(
                                uiState = uiState,
                                onSelectComponenteTab = viewModel::selectComponenteTab,
                                onSetLpSubTab = viewModel::setLpSubTab,
                                onUpdateSearchQuery = viewModel::updateSearchQuery,
                                onToggleSkill = viewModel::toggleSkill,
                                onSelectAllVisible = viewModel::selectAllVisibleSkills,
                                onClearSelection = viewModel::clearSkillsFor,
                                onToggleGeneroLp = viewModel::toggleGeneroLp,
                                onAddCustomGeneroLp = viewModel::addCustomGeneroLp
                            )

                            PlannerStep.DIVERSIFICADAS -> PartesDiversificadasScreen(
                                uiState = uiState,
                                onSelectDiversificadaTab = viewModel::selectDiversificadaTab,
                                onToggleDiversificadaSkill = viewModel::toggleDiversificadaSkill,
                                onSelectAllFor = viewModel::selectAllDiversificadasFor,
                                onClearFor = viewModel::clearDiversificadasFor
                            )

                            PlannerStep.RECURSOS_AVALIACAO -> RecursosAvaliacaoScreen(
                                uiState = uiState,
                                onSetActiveTab = viewModel::setRecursoAvaliacaoTab,
                                onSelectTargetComponente = viewModel::setTargetComponenteConfig,
                                onToggleRecurso = viewModel::toggleRecurso,
                                onApplyRecursosToAll = viewModel::applyRecursosToAllComponents,
                                onAddCustomRecurso = viewModel::addCustomRecurso,
                                onSetAvaliacaoFilterTipo = viewModel::setAvaliacaoFilterTipo,
                                onSetSomenteIndicadas = viewModel::setSomenteAvaliacoesIndicadas,
                                onToggleAvaliacao = viewModel::toggleAvaliacao,
                                onApplyAvaliacoesToAll = viewModel::applyAvaliacoesToAllComponents,
                                onAddCustomAvaliacao = viewModel::addCustomAvaliacao
                            )

                            PlannerStep.REVISAO_EXPORTAR -> {
                                val documentoPreview = remember(uiState) {
                                    viewModel.buildDocumentoData()
                                }
                                RevisaoExportarScreen(
                                    uiState = uiState,
                                    documentoPreview = documentoPreview,
                                    onUpdateEstrategia = viewModel::updateEstrategiaPersonalizada,
                                    onUpdateAdaptacaoInclusao = viewModel::updateAdaptacaoInclusao,
                                    onRegenerateInclusao = viewModel::regenerateInclusaoFor,
                                    onUpdateAdaptacaoDiversificadas = viewModel::updateAdaptacaoDiversificadas,
                                    onSaveDocxClick = {
                                        createDocxLauncher.launch(viewModel.suggestedFileName())
                                    },
                                    onShareDocxClick = ::shareGeneratedDocx
                                )
                            }
                        }
                    }

                    if (isWideScreen) {
                        StepPagerBar(
                            currentStep = uiState.currentStep,
                            onPrevious = viewModel::previousStep,
                            onNext = viewModel::nextStep
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StepPagerBar(
    currentStep: PlannerStep,
    onPrevious: () -> Unit,
    onNext: () -> Unit
) {
    Surface(
        tonalElevation = 2.dp,
        color = MaterialTheme.colorScheme.surface
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (currentStep.index > 0) {
                OutlinedButton(
                    onClick = onPrevious,
                    modifier = Modifier.testTag("btn_previous_step")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = null
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(stringResource(R.string.btn_previous))
                }
            } else {
                Spacer(modifier = Modifier.width(8.dp))
            }

            if (currentStep.index < PlannerStep.entries.lastIndex) {
                Button(
                    onClick = onNext,
                    modifier = Modifier.testTag("btn_next_step")
                ) {
                    Text(stringResource(R.string.btn_next))
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null
                    )
                }
            }
        }
    }
}

private fun stepIcon(step: PlannerStep): ImageVector = when (step) {
    PlannerStep.DADOS_GERAIS -> Icons.Filled.EditCalendar
    PlannerStep.COMPONENTES -> Icons.AutoMirrored.Filled.MenuBook
    PlannerStep.DIVERSIFICADAS -> Icons.Filled.Diversity3
    PlannerStep.RECURSOS_AVALIACAO -> Icons.Filled.Build
    PlannerStep.REVISAO_EXPORTAR -> Icons.Filled.Description
}
