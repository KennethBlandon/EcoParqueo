package uam.edu.ni.ecoparqueo.ui.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

import androidx.navigation.NavController
import kotlinx.coroutines.launch
import uam.edu.ni.ecoparqueo.data.model.EstadoParqueoDTO
import uam.edu.ni.ecoparqueo.ui.components.EcoButton
import uam.edu.ni.ecoparqueo.ui.components.EcoTextField
import uam.edu.ni.ecoparqueo.ui.navigation.NavigationRoutes
import uam.edu.ni.ecoparqueo.ui.viewmodel.ParqueoViewModel

@Composable
fun AdminDashboardScreen(
    navController: NavController,
    viewModel: ParqueoViewModel
) {
    val uiState by viewModel.uiState.collectAsState()
    val parqueosList by viewModel.parqueosList.collectAsState()
    val scope = rememberCoroutineScope()

    var showCrearForm by remember { mutableStateOf(false) }
    var zonaInput by remember { mutableStateOf("") }
    var capacidadInput by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        viewModel.obtenerDisponibilidad()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Gestión de Parqueos",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Box(
                modifier = Modifier
                    .clickable {
                        scope.launch {
                            navController.navigate(NavigationRoutes.ROLE_SELECTION) {
                                popUpTo(0)
                            }
                        }
                    }
                    .background(
                        MaterialTheme.colorScheme.errorContainer,
                        MaterialTheme.shapes.medium
                    )
                    .padding(8.dp)
            ) {
                Text("Salir", color = MaterialTheme.colorScheme.onErrorContainer)
            }
        }

        // Botón para mostrar formulario
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { showCrearForm = !showCrearForm }
                .padding(bottom = 24.dp)
        ) {
            EcoButton(
                text = if (showCrearForm) "Cancelar" else "+ Crear Nuevo Parqueo",
                onClick = { showCrearForm = !showCrearForm }
            )
        }

        // Formulario de creación
        if (showCrearForm) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        MaterialTheme.colorScheme.surface,
                        MaterialTheme.shapes.large
                    )
                    .padding(16.dp)
                    .padding(bottom = 24.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    EcoTextField(
                        value = zonaInput,
                        onValueChange = { zonaInput = it },
                        label = "Nombre de la Zona",
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                    EcoTextField(
                        value = capacidadInput,
                        onValueChange = { capacidadInput = it },
                        label = "Capacidad Total",
                        keyboardType = KeyboardType.Number,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    if (uiState is ParqueoViewModel.ParqueoUiState.Error) {
                        Text(
                            "Error: ${(uiState as ParqueoViewModel.ParqueoUiState.Error).message}",
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(bottom = 16.dp)
                        )
                    }

                    Box(modifier = Modifier.clickable {
                        viewModel.crearParqueo(zonaInput, capacidadInput)
                        zonaInput = ""
                        capacidadInput = ""
                        showCrearForm = false
                    }) {
                        EcoButton(
                            text = "Crear Parqueo",
                            onClick = {
                                viewModel.crearParqueo(zonaInput, capacidadInput)
                                zonaInput = ""
                                capacidadInput = ""
                                showCrearForm = false
                            },
                            isLoading = uiState is ParqueoViewModel.ParqueoUiState.Loading
                        )
                    }
                }
            }
        }

        // Lista de parqueos
        if (uiState is ParqueoViewModel.ParqueoUiState.Loading && parqueosList.isEmpty()) {
            Text("Cargando...", modifier = Modifier.padding(16.dp))
        } else if (uiState is ParqueoViewModel.ParqueoUiState.Error && parqueosList.isEmpty()) {
            Text(
                "Error: ${(uiState as ParqueoViewModel.ParqueoUiState.Error).message}",
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(16.dp)
            )
        } else {
            Text(
                "Parqueos Registrados",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(parqueosList) { parqueo ->
                    AdminParqueoCard(parqueo)
                }
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp)
                .clickable { viewModel.obtenerDisponibilidad() }
        ) {
            EcoButton(
                text = "Actualizar Lista",
                onClick = { viewModel.obtenerDisponibilidad() }
            )
        }
    }
}

@Composable
fun AdminParqueoCard(parqueo: EstadoParqueoDTO) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = MaterialTheme.shapes.large
            )
            .padding(16.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        parqueo.zona,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Box(
                    modifier = Modifier
                        .background(
                            color = if (parqueo.lleno) MaterialTheme.colorScheme.error
                            else MaterialTheme.colorScheme.secondary,
                            shape = MaterialTheme.shapes.small
                        )
                        .padding(8.dp)
                ) {
                    Text(
                        if (parqueo.lleno) "LLENO" else "OK",
                        color = if (parqueo.lleno) MaterialTheme.colorScheme.onError
                        else MaterialTheme.colorScheme.onSecondary,
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
            Text(
                "Disponibles: ${parqueo.disponibles}/${parqueo.disponibles + (if (parqueo.lleno) 0 else 0)}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

