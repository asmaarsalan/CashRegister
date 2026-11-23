
package com.example.cashregister.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.style.TextAlign
import com.example.cashregister.viewmodel.CashRegisterViewModel
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
@Composable
fun HomeScreen(
    viewModel: CashRegisterViewModel,
    onManagerClick: () -> Unit
){
    val context = LocalContext.current
    var showPurchaseDialog by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(10.dp)
            .statusBarsPadding(),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {

        // Heading
        Text(
            text = "Cash Register",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Select Product",
            style = MaterialTheme.typography.titleMedium
        )

        // Products
        Column(
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            viewModel.products.value.forEach { product ->
                Button(
                    onClick = { viewModel.selectProduct(product) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        "${product.name}  •  $${product.price}  •  Stock: ${product.stock}"
                    )
                }
            }
        }

        // Selected product information
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text("Selected Product", fontWeight = FontWeight.Bold)

                Text(
                    viewModel.selectedProduct.value?.name ?: "None",
                    style = MaterialTheme.typography.titleMedium
                )

                Text("Quantity: ${viewModel.quantity.value}")

                Text(
                    "Total: $${viewModel.total}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // Number keypad
        val numberRows = listOf(
            listOf(1, 2, 3),
            listOf(4, 5, 6),
            listOf(7, 8, 9)
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            numberRows.forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    row.forEach { number ->
                        Button(
                            onClick = { viewModel.enterNumber(number) },
                            modifier = Modifier
                                .weight(1f)
                                .height(40.dp)
                        ) {
                            Text(
                                number.toString(),
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                    }
                }
            }
        }

        // Clear button
        OutlinedButton(
            onClick = { viewModel.clearQuantity() },
            modifier = Modifier
                .fillMaxWidth()
                .height(36.dp)
        ) {
            Text("CLEAR")
        }

        // Buy button
        Button(
            onClick = {
                viewModel.buy()

                if (viewModel.message.value.startsWith("Your purchase is")) {
                    showPurchaseDialog = true
                }

                if (viewModel.message.value == "Insufficient stock!") {
                    Toast.makeText(
                        context,
                        "Insufficient stock!",
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (viewModel.message.value == "Select a product and enter quantity") {
                    Toast.makeText(
                        context,
                        "Select a product and enter quantity",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(44.dp)
        ) {
            Text(
                "COMPLETE PURCHASE",
                fontWeight = FontWeight.Bold
            )
        }
        // Message
        Text(
            text = viewModel.message.value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium
        )

        // Stock information
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Available Stock: ${
                    viewModel.selectedProduct.value?.stock ?: "--"
                }",
                modifier = Modifier.padding(10.dp)
            )
        }

        // Manager
        Button(
            onClick = onManagerClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(44.dp)
        ) {
            Text("MANAGER PANEL")
        }
    }
    if (showPurchaseDialog) {
        AlertDialog(
            onDismissRequest = {
                showPurchaseDialog = false
            },
            title = {
                Text("Thank You for Your Purchase!")
            },
            text = {
                Text(viewModel.message.value)
            },
            confirmButton = {
                Button(
                    onClick = {
                        showPurchaseDialog = false
                    }
                ) {
                    Text("OK")
                }
            }
        )
    }
}