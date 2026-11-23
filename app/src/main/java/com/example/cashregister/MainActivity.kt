package com.example.cashregister

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.cashregister.ui.screens.HomeScreen
import com.example.cashregister.ui.screens.ManagerScreen
import com.example.cashregister.ui.theme.CashRegisterTheme
import com.example.cashregister.viewmodel.CashRegisterViewModel
import androidx.compose.material3.Text
import com.example.cashregister.ui.screens.HistoryScreen
import com.example.cashregister.ui.screens.RestockScreen
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import com.example.cashregister.model.Purchase
import com.example.cashregister.ui.screens.PurchaseDetailsScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CashRegisterTheme {
                val navController = rememberNavController()
                val viewModel: CashRegisterViewModel = viewModel()
                var selectedPurchase by remember {
                    mutableStateOf<Purchase?>(null)
                }
                NavHost(
                    navController = navController,
                    startDestination = "home"
                ){

                    composable("home"){
                        HomeScreen(
                            viewModel = viewModel,
                            onManagerClick = {
                                navController.navigate("manager")
                            }
                        )
                    }
                    composable("manager"){
                        ManagerScreen(
                            onHistoryClick = {
                                navController.navigate("history")
                            },
                            onRestockClick = {
                                navController.navigate("restock")
                            },
                            onBackClick = {
                                navController.popBackStack()
                            }
                        )
                    }
                    composable("history") {
                        HistoryScreen(
                            purchases = viewModel.purchases.value,
                            onPurchaseClick = { purchase ->
                                selectedPurchase = purchase
                                navController.navigate("purchaseDetails")
                            },
                                    onBack = {
                                navController.navigate("manager")
                            }
                        )
                    }
                    composable("purchaseDetails") {
                        selectedPurchase?.let { purchase ->
                            PurchaseDetailsScreen(
                                purchase = purchase,
                                onBackClick = {
                                    navController.popBackStack()
                                }
                            )
                        }
                    }
                    composable("restock") {
                        RestockScreen(
                            products = viewModel.products.value,
                            message = viewModel.message.value,
                            onRestock = { product, amount ->
                                viewModel.restock(product, amount)
                            },
                            onCancel = {
                                navController.popBackStack()
                            }
                        )
                    }
                }
            }
        }
    }
}





