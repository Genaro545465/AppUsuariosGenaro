package com.example.appusuariosgenaro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

// Importaciones corregidas con 'com.example'
import com.example.appusuariosgenaro.ui.theme.AppUsuariosGenaroTheme
import com.example.appusuariosgenaro.view.ListaUsuariosScreen
import com.example.appusuariosgenaro.viewmodel.UsuariosViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Aplicamos el tema visual de tu aplicación
            AppUsuariosGenaroTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    val usuariosViewModel: UsuariosViewModel = viewModel()

                    NavHost(
                        navController = navController,
                        startDestination = "lista_usuarios"
                    ) {
                        composable("lista_usuarios") {
                            ListaUsuariosScreen(viewModel = usuariosViewModel)
                        }
                    }
                }
            }
        }
    }
}