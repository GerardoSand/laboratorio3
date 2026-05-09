package com.pdm0126.laboratorio3.navegation

import androidx.compose.runtime.Composable
import kotlinx.serialization.Serializable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import com.pdm0126.laboratorio3.screens.lista
import com.pdm0126.laboratorio3.screens.main
import com.pdm0126.laboratorio3.screens.Sensor

//Serializando las pantallas
@Serializable
object MainScreen

@Serializable
object ListaScreen

@Serializable
object SensorScreen

@Composable
fun Nav(){
    val navController = rememberNavController()

    NavHost(navController, startDestination = MainScreen) {
        composable<MainScreen>{
            main(navController)
        }

        composable<ListaScreen>{
           lista(navController)
        }

        composable<SensorScreen>{
            Sensor(navController)
        }
    }
}