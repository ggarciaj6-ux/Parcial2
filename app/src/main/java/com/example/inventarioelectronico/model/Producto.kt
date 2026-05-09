package com.example.inventarioelectronico.model

data class Producto(
    val id: Int,
    var nombre: String,
    var codigo: String,
    var categoria: String,
    var precio: String,
    var stock: String,
    var stockMinimo: String
)