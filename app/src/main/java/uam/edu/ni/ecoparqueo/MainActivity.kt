package uam.edu.ni.ecoparqueo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import uam.edu.ni.ecoparqueo.ui.navigation.EcoParqueoNavHost
import uam.edu.ni.ecoparqueo.ui.theme.EcoParqueoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EcoParqueoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    EcoParqueoApp()
                }
            }
        }
    }
}

@Composable
fun EcoParqueoApp() {
    val navController = rememberNavController()
    EcoParqueoNavHost(navController = navController)
}