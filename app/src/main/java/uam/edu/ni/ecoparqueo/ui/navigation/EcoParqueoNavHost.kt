package uam.edu.ni.ecoparqueo.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import uam.edu.ni.ecoparqueo.EcoParqueoApplication
import uam.edu.ni.ecoparqueo.ui.screens.RoleSelectionScreen
import uam.edu.ni.ecoparqueo.ui.screens.auth.LoginAdminScreen
import uam.edu.ni.ecoparqueo.ui.screens.auth.LoginEstudianteScreen
import uam.edu.ni.ecoparqueo.ui.screens.auth.LoginSeguridadScreen
import uam.edu.ni.ecoparqueo.ui.screens.auth.SignupAdminScreen
import uam.edu.ni.ecoparqueo.ui.screens.auth.SignupEstudianteScreen
import uam.edu.ni.ecoparqueo.ui.screens.auth.SignupSeguridadScreen
import uam.edu.ni.ecoparqueo.ui.screens.dashboard.AdminDashboardScreen
import uam.edu.ni.ecoparqueo.ui.screens.dashboard.EstudianteDashboardScreen
import uam.edu.ni.ecoparqueo.ui.screens.dashboard.SeguridadDashboardScreen
import uam.edu.ni.ecoparqueo.ui.viewmodel.AuthViewModel
import uam.edu.ni.ecoparqueo.ui.viewmodel.FlujoViewModel
import uam.edu.ni.ecoparqueo.ui.viewmodel.ParqueoViewModel

@Composable
fun EcoParqueoNavHost(navController: NavHostController) {
    val context = LocalContext.current
    val container = (context.applicationContext as EcoParqueoApplication).container

    val authViewModel: AuthViewModel = viewModel(factory = AuthViewModel.factory(container.authRepository))
    val parqueoViewModel: ParqueoViewModel = viewModel(factory = ParqueoViewModel.factory(container.parqueoRepository, container.authRepository))
    val flujoViewModel: FlujoViewModel = viewModel(factory = FlujoViewModel.factory(container.flujoRepository, container.authRepository))

    NavHost(navController = navController, startDestination = NavigationRoutes.ROLE_SELECTION) {
        composable(NavigationRoutes.ROLE_SELECTION) {
            RoleSelectionScreen(navController)
        }
        composable(NavigationRoutes.LOGIN_ESTUDIANTE) {
            LoginEstudianteScreen(navController, authViewModel)
        }
        composable(NavigationRoutes.SIGNUP_ESTUDIANTE) {
            SignupEstudianteScreen(navController, authViewModel)
        }
        composable(NavigationRoutes.ESTUDIANTE_DASHBOARD) {
            EstudianteDashboardScreen(navController, parqueoViewModel)
        }
        composable(NavigationRoutes.LOGIN_SEGURIDAD) {
            LoginSeguridadScreen(navController, authViewModel)
        }
        composable(NavigationRoutes.SIGNUP_SEGURIDAD) {
            SignupSeguridadScreen(navController, authViewModel)
        }
        composable(NavigationRoutes.SEGURIDAD_DASHBOARD) {
            SeguridadDashboardScreen(navController, flujoViewModel)
        }
        composable(NavigationRoutes.LOGIN_ADMIN) {
            LoginAdminScreen(navController, authViewModel)
        }
        composable(NavigationRoutes.SIGNUP_ADMIN) {
            SignupAdminScreen(navController, authViewModel)
        }
        composable(NavigationRoutes.ADMIN_DASHBOARD) {
            AdminDashboardScreen(navController, parqueoViewModel)
        }
    }
}
