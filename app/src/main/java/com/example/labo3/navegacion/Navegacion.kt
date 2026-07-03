package com.example.labo3.navegacion

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.labo3.pantallas.Clientes
import com.example.labo3.pantallas.Inicio
import com.example.labo3.pantallas.LightSensor


@Composable
fun Nav(){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "Inicio"
    ) {
        composable("Inicio") {
            Inicio(navController)
        }
        composable("Listado") {
            Clientes(navController)
        }
        composable("UserSensor") {
            LightSensor(navController)
        }
    }
}
