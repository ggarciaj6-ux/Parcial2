package com.example.inventarioelectronico.navigation

import androidx.compose.runtime.*
import androidx.navigation.compose.*
import com.example.inventarioelectronico.model.Producto
import com.example.inventarioelectronico.screens.AgregarProductoScreen
import com.example.inventarioelectronico.screens.HomeScreen
import com.example.inventarioelectronico.screens.ProductoDetalleScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    var listaProductos by remember {
        mutableStateOf(listOf<Producto>())
    }

    var productoSeleccionado by remember {
        mutableStateOf<Producto?>(null)
    }

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        composable("home") {

            HomeScreen(
                productos = listaProductos,

                onAgregarClick = {
                    navController.navigate("agregar")
                },

                onProductoClick = { producto ->

                    productoSeleccionado = producto

                    navController.navigate("detalle")
                }
            )
        }

        composable("agregar") {

            AgregarProductoScreen(

                onGuardar = { producto ->

                    listaProductos = listaProductos + producto

                    navController.popBackStack()
                }
            )
        }

        composable("detalle") {

            productoSeleccionado?.let { producto ->

                ProductoDetalleScreen(

                    producto = producto,

                    onEliminar = {

                        listaProductos =
                            listaProductos.filter { it.id != producto.id }

                        navController.popBackStack()
                    },

                    onActualizar = { actualizado ->

                        listaProductos =
                            listaProductos.map {

                                if (it.id == actualizado.id)
                                    actualizado
                                else
                                    it
                            }

                        navController.popBackStack()
                    }
                )
            }
        }
    }
}