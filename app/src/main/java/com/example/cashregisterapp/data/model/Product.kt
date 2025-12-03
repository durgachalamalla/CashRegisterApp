package com.example.cashregisterapp.data.model

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    var availableQuantity: Int
)

