package com.example.cashregisterapp.model

data class Purchase(
    val productName: String,
    val quantity: Int,
    val totalAmount: Double,
    val timestamp: String
)


