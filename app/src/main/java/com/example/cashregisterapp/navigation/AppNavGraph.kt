package com.example.cashregisterapp.navigation

// Jetpack Compose core
import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

// Navigation-Compose
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

// ViewModel integration with Compose
import androidx.lifecycle.viewmodel.compose.viewModel

// Your ViewModel
import com.example.cashregisterapp.viewmodel.CashRegisterViewModel

// Your UI screens
import com.example.cashregisterapp.ui.cashregister.CashRegisterScreen
import com.example.cashregisterapp.ui.history.PurchaseHistoryScreen


@Composable
fun AppNavGraph(viewModel: CashRegisterViewModel = viewModel()) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "cash_register") {
        composable("cash_register") {
            CashRegisterScreen(
                viewModel = viewModel,
                onPay = {
                    viewModel.confirmPurchase()
                    navController.navigate("history")
                }
            )
        }
        composable("history") {
            PurchaseHistoryScreen(
                viewModel = viewModel,
                // The popBackStack() function handles navigating back to the previous destination on the stack, which is "cash_register"
                onBackToShop = { navController.popBackStack() }
            )
        }
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun AppNavGraphPreview() {
    AppNavGraph(viewModel = CashRegisterViewModel())
}