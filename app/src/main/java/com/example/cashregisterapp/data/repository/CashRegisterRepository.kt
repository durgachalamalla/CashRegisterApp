package com.example.cashregisterapp.data.repository

import com.example.cashregisterapp.data.model.Product

import com.example.cashregisterapp.model.Purchase


class CashRegisterRepository {
    private val products = mutableListOf(
        Product(1, "Pants", 20.44, 10),
        Product(2, "Shoes", 10.44, 100),
        Product(3, "Hats", 5.90, 30)
    )

    private val purchases = mutableListOf<Purchase>()

    fun getProducts(): List<Product> = products

    fun addPurchase(purchase: Purchase) {
        purchases.add(purchase)
    }

    fun getPurchases(): List<Purchase> = purchases

    fun updateProductQuantity(productId: Int, quantityPurchased: Int) {
        products.find { it.id == productId }?.let {
            it.availableQuantity -= quantityPurchased
        }
    }
}
