package com.example.myapplication

enum class Tipo {
    INGRESO, GASTO
}

data class Transaccion(
    val titulo: String,
    val fecha: String,
    val monto: Double,
    val tipo: Tipo
)