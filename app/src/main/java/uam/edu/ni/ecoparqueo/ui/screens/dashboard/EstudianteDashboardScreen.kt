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
import androidx.compose.ui.unit.dp

import androidx.navigation.NavController
import kotlinx.coroutines.launch
import uam.edu.ni.ecoparqueo.data.model.EstadoParqueoDTO
import uam.edu.ni.ecoparqueo.ui.components.EcoButton
import uam.edu.ni.ecoparqueo.ui.navigation.NavigationRoutes
import uam.edu.ni.ecoparqueo.ui.viewmodel.ParqueoViewModel

@Composable
fun EstudianteDashboardScreen(
    navController: NavController,
    viewModel: ParqueoViewModel
) {
    val uiState by viewModel.uiState.collectAsState()
    val parqueosList by viewModel.parqueosList.collectAsState()
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        viewModel.obtenerDisponibilidad()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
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
                "Disponibilidad de Parqueos",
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

        if (uiState is ParqueoViewModel.ParqueoUiState.Loading) {
            Text("Cargando...", modifier = Modifier.padding(16.dp))
        } else if (uiState is ParqueoViewModel.ParqueoUiState.Error) {
            Text(
                "Error: ${(uiState as ParqueoViewModel.ParqueoUiState.Error).message}",
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(16.dp)
            )
        }

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(parqueosList) { parqueo ->
                ParqueoCard(parqueo)
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp)
                .clickable { viewModel.obtenerDisponibilidad() }
        ) {
            EcoButton(
                text = "Actualizar",
                onClick = { viewModel.obtenerDisponibilidad() }
            )
        }
    }
}

@Composable
fun ParqueoCard(parqueo: EstadoParqueoDTO) {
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
                Text(
                    parqueo.zona,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.primary
                )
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
                        if (parqueo.lleno) "LLENO" else "DISPONIBLE",
                        color = if (parqueo.lleno) MaterialTheme.colorScheme.onError
                        else MaterialTheme.colorScheme.onSecondary,
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
            Text(
                "Espacios disponibles: ${parqueo.disponibles}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

