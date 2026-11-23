package com.example.cashregister.viewmodel

import androidx.lifecycle.ViewModel
import com.example.cashregister.data.CashRegisterRepository
import com.example.cashregister.model.Purchase
import com.example.cashregister.model.Product
import androidx.compose.runtime.mutableStateOf
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CashRegisterViewModel : ViewModel() {

    private val repository = CashRegisterRepository()

    var products = mutableStateOf(repository.products.toList())
        private set

    var selectedProduct = mutableStateOf<Product?>(null)
        private set

    var quantity = mutableStateOf("")
        private set

    var message = mutableStateOf("")
        private set

    var purchases = mutableStateOf(repository.purchases.toList())
        private set

    val total: Double
        get() = (selectedProduct.value?.price ?: 0.0)*
        (quantity.value.toIntOrNull() ?: 0)

    fun selectProduct(product: Product) {
        selectedProduct.value = product
        quantity.value = ""
        message.value = ""
    }

    fun enterNumber(number: Int) {
        quantity.value += number.toString()
    }

    fun clearQuantity() {
        quantity.value = ""
    }

    fun buy() {
        val product = selectedProduct.value
        val requested = quantity.value.toIntOrNull()

        if (product == null || requested == null || requested <= 0) {
            message.value = "Select a product and enter quantity"
            return
        }

        if (requested > product.stock) {
            message.value = "Insufficient stock!"
            return
        }

        val purchaseTotal = product.price * requested

        product.stock -= requested

        repository.purchases.add(
            Purchase(
                id = repository.purchases.size + 1,
                productName = product.name,
                quantity = requested,
                total = purchaseTotal,
                date = SimpleDateFormat(
                    "yyyy-MM-dd HH:mm",
                    Locale.getDefault()
                ).format(Date())
            )
        )

        products.value = repository.products.toList()
        purchases.value = repository.purchases.toList()

        message.value = "Your purchase is $requested ${product.name} for \$${purchaseTotal}"
        quantity.value = ""
    }
    fun restock(product: Product, amount: Int) {
        if (amount > 0) {
            product.stock += amount
            products.value = repository.products.toList()
            message.value = "${product.name} restocked successfully!"
        }
    }
}