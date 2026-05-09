package com.pdm0126.laboratorio3.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun lista(navController: NavHostController) {

    val ListaClientes = rememberSaveable() { mutableStateListOf<String>("Pepe") }

    var nombre by rememberSaveable() { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Button(
            onClick = {
                //Action reservada a quitar la ultima capa de nav
                navController.popBackStack()
            }
        ) {
            Text("Regresar")
        }

        TextField(
            value = nombre,
            //Cambian el valor entonces la variable se actualiza la variable
            onValueChange = { newText ->
                nombre = newText
            },
            label = { Text("Ingresar nombres") },
            modifier = Modifier.padding(11.dp)
        )
        Button(
            //On click la variable se a;ade a la lista
            onClick = { ListaClientes.add(nombre)
                //Se cambia la val a vacio para resetear el valor
                nombre = ""},
            modifier = Modifier.padding(10.dp)
        ) {
            Text("Agregar Cliente")
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Listado de nombres y \n posicion en la lista: ",
                textAlign = TextAlign.Center,
                fontSize = 14.sp,
                color = Color.White
            )

            Button(
                onClick = { ListaClientes.clear() }
            ) {
                Text("Limpiar Cliente")
            }
        }
        LazyColumn(
            modifier = Modifier
                .fillMaxHeight(1f)
        ) {
            //Listar items, se declara una i, funcionando como el bucle for
            itemsIndexed(ListaClientes.toList()) { i, item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        //Texts para llamar los valores
                        text = "${item} - ",
                        fontSize = 14.sp,
                        color = Color.White
                    )
                    Text(
                        //Numero de listado
                        text = (i + 1).toString(),
                        fontSize = 14.sp,
                        color = Color.White
                    )
                }
            }
        }
    }
}