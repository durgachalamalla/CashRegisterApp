package com.example.cashregisterapp.ui.history

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.cashregisterapp.model.Purchase
import com.example.cashregisterapp.viewmodel.CashRegisterViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PurchaseHistoryScreen(
    viewModel: CashRegisterViewModel = viewModel(),
    onBackToShop: () -> Unit // This will be the function to navigate back
) {
    val purchases = viewModel.purchases.collectAsState().value
    val bgColor = Color(0xFF00BCD4) // background color for the title bar

    // Use Scaffold for proper screen structure, including TopAppBar
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    // Use a Box to replicate the  colored title bar appearance
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(bgColor) // Apply background color here
                            .padding(vertical = 4.dp)
                    ) {
                        Text(
                            text = "Assignment_2",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onPrimary // Use an appropriate contrasting color
                        )
                    }
                },
                navigationIcon = {
                    // Back Navigation Arrow Icon Button
                    IconButton(onClick = onBackToShop) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back to Cash Register",
                            tint = MaterialTheme.colorScheme.onPrimary // Match title color
                        )
                    }
                },
                // Set the colors for the TopAppBar itself to match the desired look
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = bgColor // Set the background of the TopAppBar
                )
            )
        }
    ) { paddingValues ->
        // Main content column
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues) // Apply padding from the Scaffold
                .padding(horizontal = 16.dp)
        ) {

            Text("Purchase History", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(8.dp))

            // Purchase History List
            LazyColumn(
                modifier = Modifier.weight(1f) // Makes the LazyColumn take up available space
            ) {
                items(purchases) { purchase ->
                    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                        Text("Product: ${purchase.productName}")
                        Text("Quantity: ${purchase.quantity}")
                        Text("Total: ${purchase.totalAmount}")
                        Text("Time: ${purchase.timestamp}")
                    }
                    Divider() // Add a subtle divider between purchases
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // The original button is no longer strictly needed for navigation back,
            // but I'll keep it as a 'Continue Shopping' call-to-action button
            // and have it use the same onBackToShop action.

//            Button(
//                onClick = onBackToShop, // Uses the same back action
//                modifier = Modifier.fillMaxWidth()
//            ) {
//                Text("Continue Shopping")
//            }
        }
    }
}

//@Preview(showBackground = true)
//@Composable
//fun PurchaseHistoryScreenPreview() {
//    val dummyPurchases = listOf(
//        Purchase("Shoes", 2, 20.88, "2025-12-01 17:30"),
//        Purchase("Pante", 1, 20.44, "2025-12-01 17:35"),
//        Purchase("Hats", 3, 17.70, "2025-12-01 17:40")
//    )

    // ✅ Fake ViewModel just for preview
//    class FakeCashRegisterViewModel : CashRegisterViewModel() {
//        private val _purchases = MutableStateFlow(dummyPurchases)
//        override val purchases: StateFlow<List<Purchase>> = _purchases
//    }
//
//    PurchaseHistoryScreen(viewModel = FakeCashRegisterViewModel())
//}
