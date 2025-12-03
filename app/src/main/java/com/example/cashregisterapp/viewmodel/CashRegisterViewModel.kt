package com.example.cashregisterapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cashregisterapp.data.model.Product

import com.example.cashregisterapp.data.repository.CashRegisterRepository
import com.example.cashregisterapp.model.Purchase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

open class CashRegisterViewModel(
    private val repository: CashRegisterRepository = CashRegisterRepository()
) : ViewModel() {

    private val _products = MutableStateFlow(repository.getProducts())
    open val products: StateFlow<List<Product>> = _products

    private val _selectedProduct = MutableStateFlow<Product?>(null)
    val selectedProduct: StateFlow<Product?> = _selectedProduct

    private val _quantity = MutableStateFlow(0)
    val quantity: StateFlow<Int> = _quantity

    private val _purchases = MutableStateFlow(repository.getPurchases())
    val purchases: StateFlow<List<Purchase>> = _purchases

    val totalAmount: StateFlow<Double> = combine(_selectedProduct, _quantity) { product, qty ->
        product?.price?.times(qty) ?: 0.0
    }.stateIn(viewModelScope, SharingStarted.Eagerly, 0.0)

    fun selectProduct(product: Product) {
        _selectedProduct.value = product
        _quantity.value = 0
    }

    fun enterDigit(digit: Int) {
        _quantity.value = _quantity.value * 10 + digit
    }

    fun clearQuantity() {
        _quantity.value = 0
    }

    fun confirmPurchase() {
        val product = _selectedProduct.value ?: return
        val qty = _quantity.value

        if (qty > 0 && qty <= product.availableQuantity) {
            // Update product quantity
            product.availableQuantity -= qty
            _products.value = _products.value.toList() // trigger recomposition

            // Create a new purchase record
            val purchase = Purchase(
                productName = product.name,
                quantity = qty,
                totalAmount = product.price * qty,
                timestamp = java.time.LocalDateTime.now().toString()
            )

            // Add to purchases list
            _purchases.value = _purchases.value + purchase

            // Reset quantity
            _quantity.value = 0
            _selectedProduct.value = null
        }
    }

}
