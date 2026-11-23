package com.example.cashregister.model

data class Product (
    val id: Int,
    val name: String,
    val price: Double,
    var stock: Int
)