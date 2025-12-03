package com.example.cashregisterapp.data.repository



import com.example.cashregisterapp.data.model.Product

object ProductRepository {
    private val products = mutableListOf(
        Product(id = 1, name = "Pante", price = 20.44, availableQuantity = 10),
        Product(id = 2, name = "Shoes", price = 10.44, availableQuantity = 100),
        Product(id = 3, name = "Hats", price = 5.90, availableQuantity = 30)
    )

    fun getProducts(): List<Product> = products

    fun updateQuantity(productId: Int, quantityPurchased: Int) {
        products.find { it.id == productId }?.let {
            it.availableQuantity -= quantityPurchased
        }
    }
}
