package com.example.cashregister.data

import com.example.cashregister.model.Product
import com.example.cashregister.model.Purchase

class CashRegisterRepository {

    val products = mutableListOf(
        Product(1, "Milk", 4.50, 10),
        Product(2, "Bread", 3.00, 8),
        Product(3, "Eggs", 5.00, 12),
        Product(4, "Rice", 10.00, 5)
    )

    val purchases = mutableListOf<Purchase>()

}