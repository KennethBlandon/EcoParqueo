package uam.edu.ni.ecoparqueo.ui.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import uam.edu.ni.ecoparqueo.ui.components.EcoButton
import uam.edu.ni.ecoparqueo.ui.components.EcoTextField
import uam.edu.ni.ecoparqueo.ui.navigation.NavigationRoutes
import uam.edu.ni.ecoparqueo.ui.viewmodel.AuthViewModel

@Composable
fun LoginEstudianteScreen(navController: NavController, viewModel: AuthViewModel) {
    var carnet by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val uiState by viewModel.uiState.collectAsState()
    var errorMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(uiState) {
        when (uiState) {
            is AuthViewModel.AuthUiState.Success -> navController.navigate(NavigationRoutes.ESTUDIANTE_DASHBOARD) { popUpTo(NavigationRoutes.ROLE_SELECTION) }
            is AuthViewModel.AuthUiState.Error -> errorMessage = (uiState as AuthViewModel.AuthUiState.Error).message
            else -> errorMessage = null
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Login Estudiante", style = MaterialTheme.typography.displaySmall, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(bottom = 32.dp))
        EcoTextField(value = carnet, onValueChange = { carnet = it }, label = "Carnet", modifier = Modifier.padding(bottom = 16.dp))
        EcoTextField(value = password, onValueChange = { password = it }, label = "Contraseña", isPassword = true, modifier = Modifier.padding(bottom = 24.dp))
        errorMessage?.let { Text("⚠️ $it", color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(bottom = 16.dp)) }
        EcoButton(text = "Ingresar", onClick = { viewModel.loginEstudiante(carnet, password) }, isLoading = uiState is AuthViewModel.AuthUiState.Loading)
        Text("¿No tienes cuenta? Regístrate", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(top = 16.dp).clickable { navController.navigate(NavigationRoutes.SIGNUP_ESTUDIANTE) })
        Text("← Volver", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(top = 12.dp).clickable { navController.popBackStack() })
    }
}

@Composable
fun SignupEstudianteScreen(navController: NavController, viewModel: AuthViewModel) {
    var nombre by remember { mutableStateOf("") }
    var carnet by remember { mutableStateOf("") }
    var carrera by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordConfirm by remember { mutableStateOf("") }
    val uiState by viewModel.uiState.collectAsState()
    var errorMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(uiState) {
        when (uiState) {
            is AuthViewModel.AuthUiState.Success -> navController.navigate(NavigationRoutes.ESTUDIANTE_DASHBOARD) { popUpTo(NavigationRoutes.ROLE_SELECTION) }
            is AuthViewModel.AuthUiState.Error -> errorMessage = (uiState as AuthViewModel.AuthUiState.Error).message
            else -> errorMessage = null
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Regístrate", style = MaterialTheme.typography.displaySmall, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(bottom = 32.dp))
        EcoTextField(value = nombre, onValueChange = { nombre = it }, label = "Nombre completo", modifier = Modifier.padding(bottom = 16.dp))
        EcoTextField(value = carnet, onValueChange = { carnet = it }, label = "Carnet", modifier = Modifier.padding(bottom = 16.dp))
        EcoTextField(value = carrera, onValueChange = { carrera = it }, label = "Carrera", modifier = Modifier.padding(bottom = 16.dp))
        EcoTextField(value = password, onValueChange = { password = it }, label = "Contraseña", isPassword = true, modifier = Modifier.padding(bottom = 16.dp))
        EcoTextField(value = passwordConfirm, onValueChange = { passwordConfirm = it }, label = "Confirmar contraseña", isPassword = true, modifier = Modifier.padding(bottom = 24.dp))
        errorMessage?.let { Text("⚠️ $it", color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(bottom = 16.dp)) }
        EcoButton(
            text = "Crear Cuenta",
            onClick = { if (password == passwordConfirm) viewModel.signupEstudiante(nombre, carnet, carrera, password) else errorMessage = "Las contraseñas no coinciden" },
            isLoading = uiState is AuthViewModel.AuthUiState.Loading
        )
        Text("¿Ya tienes cuenta? Inicia sesión", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(top = 16.dp).clickable { navController.popBackStack() })
    }
}
