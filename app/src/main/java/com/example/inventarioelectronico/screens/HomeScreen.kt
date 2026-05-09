package com.example.inventarioelectronico.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.inventarioelectronico.model.Producto

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    productos: List<Producto>,
    onAgregarClick: () -> Unit,
    onProductoClick: (Producto) -> Unit
) {

    var busqueda by remember {
        mutableStateOf("")
    }

    val productosFiltrados = productos.filter {

        it.nombre.contains(busqueda, true) ||
                it.codigo.contains(busqueda, true)
    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text("Inventario Electrónico")
                }
            )
        },

        floatingActionButton = {

            FloatingActionButton(
                onClick = onAgregarClick
            ) {

                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Agregar"
                )
            }
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {

            OutlinedTextField(
                value = busqueda,
                onValueChange = {
                    busqueda = it
                },

                label = {
                    Text("Buscar producto")
                },

                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn {

                items(productosFiltrados) { producto ->

                    val stockActual =
                        producto.stock.toIntOrNull() ?: 0

                    val stockMinimo =
                        producto.stockMinimo.toIntOrNull() ?: 0

                    val colorFondo =

                        if (stockActual <= stockMinimo)
                            Color(0xFFFFEBEE)
                        else
                            Color(0xFFE8F5E9)

                    ElevatedCard(

                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),

                        onClick = {
                            onProductoClick(producto)
                        }
                    ) {

                        Column(
                            modifier = Modifier
                                .background(colorFondo)
                                .padding(16.dp)
                        ) {

                            Text(
                                text = producto.nombre,
                                style = MaterialTheme.typography.titleLarge
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text("Código: ${producto.codigo}")

                            Text("Categoría: ${producto.categoria}")

                            Text("Precio: Q.${producto.precio}")

                            Text("Stock: ${producto.stock}")

                            Text("Mínimo: ${producto.stockMinimo}")

                            if (stockActual <= stockMinimo) {

                                Spacer(modifier = Modifier.height(10.dp))

                                Row {

                                    Icon(
                                        imageVector = Icons.Default.Warning,
                                        contentDescription = null,
                                        tint = Color.Red
                                    )

                                    Spacer(
                                        modifier = Modifier.width(8.dp)
                                    )

                                    Text(
                                        text = "Stock bajo",
                                        color = Color.Red
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}