package com.example.inventarioelectronico.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.inventarioelectronico.model.Producto

@Composable
fun ProductoDetalleScreen(
    producto: Producto,
    onEliminar: () -> Unit,
    onActualizar: (Producto) -> Unit
) {

    var nombre by remember { mutableStateOf(producto.nombre) }
    var codigo by remember { mutableStateOf(producto.codigo) }
    var categoria by remember { mutableStateOf(producto.categoria) }
    var precio by remember { mutableStateOf(producto.precio) }
    var stock by remember { mutableStateOf(producto.stock) }
    var stockMinimo by remember { mutableStateOf(producto.stockMinimo) }

    var mostrarDialogo by remember {
        mutableStateOf(false)
    }

    if (mostrarDialogo) {

        AlertDialog(

            onDismissRequest = {
                mostrarDialogo = false
            },

            title = {
                Text("Eliminar producto")
            },

            text = {
                Text("¿Seguro que deseas eliminar este producto?")
            },

            confirmButton = {

                Button(
                    onClick = {
                        mostrarDialogo = false
                        onEliminar()
                    }
                ) {
                    Text("Sí")
                }
            },

            dismissButton = {

                OutlinedButton(
                    onClick = {
                        mostrarDialogo = false
                    }
                ) {
                    Text("No")
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Detalle Producto",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = codigo,
            onValueChange = { codigo = it },
            label = { Text("Código") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = categoria,
            onValueChange = { categoria = it },
            label = { Text("Categoría") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = precio,
            onValueChange = { precio = it },
            label = { Text("Precio") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = stock,
            onValueChange = { stock = it },
            label = { Text("Stock") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = stockMinimo,
            onValueChange = { stockMinimo = it },
            label = { Text("Stock mínimo") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                val actualizado = producto.copy(
                    nombre = nombre,
                    codigo = codigo,
                    categoria = categoria,
                    precio = precio,
                    stock = stock,
                    stockMinimo = stockMinimo
                )

                onActualizar(actualizado)
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Actualizar")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {

                val stockActual =
                    stock.toIntOrNull() ?: 0

                if (stockActual > 0) {

                    stock =
                        (stockActual - 1).toString()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Retirar 1 unidad del stock")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                mostrarDialogo = true
            },

            modifier = Modifier.fillMaxWidth(),

            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.error
            )
        ) {

            Text("Eliminar")
        }
    }
}