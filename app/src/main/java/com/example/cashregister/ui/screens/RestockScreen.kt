package com.example.cashregister.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.cashregister.model.Product
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext

@Composable
fun RestockScreen(
    products: List<Product>,
    onRestock: (Product, Int) -> Unit,
    onCancel: () -> Unit,
    message: String
){
    val context = LocalContext.current
    var selectedProduct by remember { mutableStateOf<Product?>(null) }
    var quantity by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF6F4EE))
            .padding(horizontal = 24.dp, vertical = 40.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            "Restock Inventory",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
        Text(message)

        products.forEach { product ->
            Button(
                onClick = { selectedProduct = product },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp) ) {
                Text("${product.name} (Stock: ${product.stock})")
            }
        }

        Text(
            text = "Selected: ${selectedProduct?.name ?: "None"}",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(top = 8.dp)
        )

        TextField(
            value = quantity,
            onValueChange = { quantity = it },
            label = { Text("Quantity to add") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        )

        Button(
            onClick = {
                val amount = quantity.toIntOrNull()

                if (selectedProduct != null && amount != null && amount > 0) {
                    onRestock(selectedProduct!!, amount)
                } else {
                    Toast.makeText(
                        context,
                        "Select a product and enter a quantity",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)) {
            Text("OK")
        }

        Button(
            onClick = onCancel,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp)) {
            Text("Cancel")
        }
    }
}
