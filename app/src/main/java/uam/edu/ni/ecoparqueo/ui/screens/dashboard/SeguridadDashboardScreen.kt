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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import uam.edu.ni.ecoparqueo.ui.components.EcoButton
import uam.edu.ni.ecoparqueo.ui.components.EcoTextField
import uam.edu.ni.ecoparqueo.ui.navigation.NavigationRoutes
import uam.edu.ni.ecoparqueo.ui.viewmodel.FlujoViewModel

@Composable
fun SeguridadDashboardScreen(
    navController: NavController,
    viewModel: FlujoViewModel
) {
    var placaVehiculo by remember { mutableStateOf("") }
    var idParqueo by remember { mutableStateOf("") }
    var registroMode by remember { mutableStateOf<String?>(null) } // "entrada" o "salida"
    val uiState by viewModel.uiState.collectAsState()
    val ultimoRegistro by viewModel.ultimoRegistro.collectAsState()
    val scope = rememberCoroutineScope()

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
                "Registro de Flujo",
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

        // Botones de selección de modo
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .background(
                        if (registroMode == "entrada") MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.surface,
                        MaterialTheme.shapes.medium
                    )
                    .clickable { registroMode = "entrada" }
                    .padding(12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "Entrada",
                    color = if (registroMode == "entrada") MaterialTheme.colorScheme.onPrimary
                    else MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.labelLarge
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .background(
                        if (registroMode == "salida") MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.surface,
                        MaterialTheme.shapes.medium
                    )
                    .clickable { registroMode = "salida" }
                    .padding(12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "Salida",
                    color = if (registroMode == "salida") MaterialTheme.colorScheme.onPrimary
                    else MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }

        if (registroMode == "entrada") {
            EcoTextField(
                value = placaVehiculo,
                onValueChange = { placaVehiculo = it.uppercase() },
                label = "Placa del Vehículo (ej: ABC-123)",
                modifier = Modifier.padding(bottom = 16.dp)
            )
            EcoTextField(
                value = idParqueo,
                onValueChange = { idParqueo = it },
                label = "ID del Parqueo",
                keyboardType = KeyboardType.Number,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            if (uiState is FlujoViewModel.FlujoUiState.Error) {
                Text(
                    "Error: ${(uiState as FlujoViewModel.FlujoUiState.Error).message}",
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(bottom = 16.dp),
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Box(modifier = Modifier.clickable {
                if (placaVehiculo.isNotEmpty() && idParqueo.isNotEmpty()) {
                    try {
                        viewModel.registrarEntrada(placaVehiculo, idParqueo.toLong())
                    } catch (e: NumberFormatException) {
                        // Error will be shown in UI
                    }
                }
            }) {
                EcoButton(
                    text = "Registrar Entrada",
                    onClick = {
                        if (placaVehiculo.isNotEmpty() && idParqueo.isNotEmpty()) {
                            try {
                                viewModel.registrarEntrada(placaVehiculo, idParqueo.toLong())
                                placaVehiculo = ""
                                idParqueo = ""
                            } catch (e: NumberFormatException) {
                                // Error handled
                            }
                        }
                    },
                    isLoading = uiState is FlujoViewModel.FlujoUiState.Loading
                )
            }
        } else if (registroMode == "salida") {
            EcoTextField(
                value = placaVehiculo,
                onValueChange = { placaVehiculo = it.uppercase() },
                label = "Placa del Vehículo (ej: ABC-123)",
                modifier = Modifier.padding(bottom = 24.dp)
            )

            if (uiState is FlujoViewModel.FlujoUiState.Error) {
                Text(
                    "Error: ${(uiState as FlujoViewModel.FlujoUiState.Error).message}",
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(bottom = 16.dp),
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Box(modifier = Modifier.clickable {
                if (placaVehiculo.isNotEmpty()) {
                    viewModel.registrarSalida(placaVehiculo = placaVehiculo)
                }
            }) {
                EcoButton(
                    text = "Registrar Salida",
                    onClick = {
                        if (placaVehiculo.isNotEmpty()) {
                            viewModel.registrarSalida(placaVehiculo = placaVehiculo)
                            placaVehiculo = ""
                        }
                    },
                    isLoading = uiState is FlujoViewModel.FlujoUiState.Loading
                )
            }
        }

        // Mostrar último registro
        if (ultimoRegistro != null) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        MaterialTheme.colorScheme.secondaryContainer,
                        MaterialTheme.shapes.large
                    )
                    .padding(16.dp)
                    .padding(top = 24.dp)
            ) {
                Column {
                    Text(
                        "✓ ${(uiState as? FlujoViewModel.FlujoUiState.Success)?.message ?: "Registro procesado"}",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        "Placa: ${ultimoRegistro!!.placaVehiculo}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                    Text(
                        "Zona: ${ultimoRegistro!!.zona}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
        }
    }
}

