package com.example.cashregister.model

data class Purchase(
    val id: Int,
    val productName: String,
    val quantity: Int,
    val total: Double,
    val date: String
)