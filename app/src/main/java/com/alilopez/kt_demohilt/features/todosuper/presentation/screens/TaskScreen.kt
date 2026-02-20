package com.alilopez.kt_demohilt.features.todosuper.presentation.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.alilopez.kt_demohilt.features.todosuper.presentation.components.AddTaskDialog
import com.alilopez.kt_demohilt.features.todosuper.presentation.components.TaskItem
import com.alilopez.kt_demohilt.features.todosuper.presentation.viewmodels.TaskViewModel
import com.alilopez.kt_demohilt.features.todosuper.presentation.viewmodels.TaskViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TasksScreen(
    viewModel: TaskViewModel = hiltViewModel()
) {
    // Usamos collectAsStateWithLifecycle para que sea seguro con el ciclo de vida
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // Estado local para controlar si se muestra el diálogo de agregar
    var showAddDialog by remember { mutableStateOf(false) }
    // Estado para mostrar mensajes (Snackbars)
    val snackbarHostState = remember { SnackbarHostState() }

    // Efecto para mostrar errores en el Snackbar si ocurren
    LaunchedEffect(uiState.error) {
        uiState.error?.let { error ->
            snackbarHostState.showSnackbar(error)
            viewModel.clearError() // Limpiamos el error después de mostrarlo
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "Todo Super",
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Agregar Tarea")
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->

        // Contenido principal
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when {
                // 1. Cargando
                uiState.isLoading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }

                // 2. Lista Vacía (Opcional, se ve mejor que la pantalla blanca)
                uiState.tasks.isEmpty() && !uiState.isLoading -> {
                    Text(
                        text = "No tienes tareas pendientes 🎉",
                        modifier = Modifier.align(Alignment.Center),
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.Gray
                    )
                }

                // 3. Lista de Tareas
                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(bottom = 80.dp) // Espacio para el FAB
                    ) {
                        items(
                            items = uiState.tasks,
                            key = { it.id } // Importante para rendimiento en Compose
                        ) { task ->
                            TaskItem(
                                task = task,
                                onToggle = { isChecked ->
                                    viewModel.toggleTaskStatus(task.id, isChecked)
                                },
                                onDelete = {
                                    viewModel.deleteTask(task.id)
                                }
                            )
                        }
                    }
                }
            }

            // 4. Diálogo de Agregar (se muestra sobre todo si el estado es true)
            if (showAddDialog) {
                AddTaskDialog(
                    onDismiss = { showAddDialog = false },
                    onConfirm = { title, desc, priority ->
                        viewModel.addTask(title, desc, priority)
                        showAddDialog = false
                    }
                )
            }
        }
    }
}