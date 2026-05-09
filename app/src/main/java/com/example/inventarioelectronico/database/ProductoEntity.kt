package com.example.inventarioelectronico.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "productos")
data class ProductoEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val nombre: String,
    val codigo: String,
    val categoria: String,
    val precio: String,
    val stock: String,
    val stockMinimo: String
)