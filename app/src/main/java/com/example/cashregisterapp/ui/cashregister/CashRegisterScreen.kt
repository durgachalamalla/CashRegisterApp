package com.example.cashregisterapp.ui.cashregister

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cashregisterapp.data.model.Product
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.material3.Divider
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

import com.example.cashregisterapp.viewmodel.CashRegisterViewModel

@SuppressLint("StateFlowValueCalledInComposition")
@Composable
fun CashRegisterScreen(
    viewModel: CashRegisterViewModel,
    onPay: () -> Unit
) {
    val productsState = viewModel.products.collectAsState()
    val selectedProductState = viewModel.selectedProduct.collectAsState()
    val quantityState = viewModel.quantity.collectAsState()

    val products = productsState.value
    val selectedProduct = selectedProductState.value
    val quantity = quantityState.value
    // STATE FOR ERROR MESSAGE
     var errorMessage by remember { mutableStateOf<String?>(null) } // Error message state

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val bgColor = Color(0xFF00BCD4)
        val buttonColor = Color(0xFF00BCD4)

        Text(
            text = "Assignment_2",
            style = MaterialTheme.typography.titleLarge,
            color = Color.White,
            modifier = Modifier
                .fillMaxWidth()
                .background(bgColor, shape = RoundedCornerShape(6.dp))
                .padding(8.dp)
        )

        Spacer(Modifier.height(25.dp))

        // START OF MODIFICATION: Align "Product" and "Total"
        if (selectedProduct != null ) {

            //Calculate the total safely and format it to 2 decimal places
            val totalAmount = selectedProduct.price * quantity
            val formattedTotal = String.format("%.2f", totalAmount)

            // Display selected product name and calculated total
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                // Product Name (Left-aligned)
                Text(
                    text = selectedProduct.name,
                    style = MaterialTheme.typography.titleLarge
                )

                // Total Amount (Right-aligned)
                Text(
                    text =formattedTotal,
                        //
                        //"Total: ${formattedTotal.price.times(quantity) ?: 0.0}",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        } else {
            // Display "Product" and "Total" placeholder text
            Row(
                modifier = Modifier.fillMaxWidth()
                .padding(horizontal = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // "Product" Text (Left-aligned)
                Text("Product", style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.weight(0.5f),
                    textAlign = TextAlign.Center )

                // "Total" Text (Right-aligned)
                Text("Total", style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.weight(0.5f),
                    textAlign = TextAlign.Center)
            }
        }

       // ERROR MESSAGE DISPLAY
        errorMessage?.let {
            Text(
                text = it,
                color = Color.Red,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
        // END OF MODIFICATION

        Spacer(Modifier.height(26.dp))

        // ... (The rest of the screen remains the same)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .weight(3f)
                    .padding(end = 8.dp)
            ) {
                NumberPad(
                    //  Check stock limit before accepting the new digit
                    onDigit = { newDigit ->
                        val product = selectedProduct
                        val currentQuantityString = if (quantity == 0) "" else quantity.toString()
                        val potentialQuantityString = currentQuantityString + newDigit
                        val potentialQuantity = potentialQuantityString.toIntOrNull() ?: 0

                        errorMessage = null // Clear error when input starts

                        if (product != null && potentialQuantity > product.availableQuantity) {
                            errorMessage = "Quantity exceeds available stock of ${product.availableQuantity}."

                            // if the potential quantity is too high.
                        } else {
                            // Only enter the digit if the quantity is within stock limits
                            viewModel.enterDigit(newDigit)
                        }
                    },
                    //  Clear error message when the quantity is cleared
                    onClear = {
                        errorMessage = null // Clear error when 'C' is pressed
                        viewModel.clearQuantity()
                    }
                )
            }

            Button(
                onClick = {

                        //Restore the error message reset at the start of the click handler
                       errorMessage = null

                    val product = selectedProduct // Create a local, immutable reference

                    // 1. Check if a product has been selected
                    if (product == null) {
                        errorMessage = "Please select a product."
                    }
                    // 2. Now that 'product' is smart-cast to non-null within this scope, check quantity conditions
                    else if (quantity <= 0) {
                        errorMessage = "Please enter a quantity greater than zero."
                    }
                    // 3. Check against available stock
                    else if (quantity > product.availableQuantity) {
                        errorMessage = "Quantity exceeds available stock of ${product.availableQuantity}."
                    }
                    // 4. All checks passed
                    else {

                        // Validation passed: execute purchase logic
                        viewModel.confirmPurchase()
                        onPay()
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
                shape = RectangleShape,
                modifier = Modifier
                    .padding(4.dp)
                    .weight(1.5f)
                    .fillMaxHeight(fraction = 0.3f)
            ) {
                Text("BUY", color = Color.Black)
            }
        }

        Spacer(Modifier.height(8.dp))
        Text("Quantity", style = MaterialTheme.typography.titleMedium)

        // Product list
        products.forEach { product ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .clickable(
                        indication = LocalIndication.current,
                        interactionSource = remember { MutableInteractionSource() }
                    ) {
                        //Clear any previous error message
                        errorMessage = null
                        viewModel.selectProduct(product)
                    }
                    .padding(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically // Center vertically for cleaner alignment
                ) {
                    // First Column: Item Name (product.name) and Price (product.price)
                    Column {
                        Text(
                            text = product.name,
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color.Black
                        )
                        Spacer(modifier = Modifier.height(4.dp)) // Small space between name and price
                        Text(
                            text = "${product.price}", // Assuming price is a Decimal/Float value
                            style = MaterialTheme.typography.bodyMedium, // Smaller style for price
                            color = Color.DarkGray
                        )
                    }
                    // Second Column: Quantity (product.availableQuantity)
                    Text(
                        text = "${product.availableQuantity}",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.Black
                    )

                }

            }
            Divider()
        }

    }
}


@Preview(showBackground = true)
@Composable
fun CashRegisterScreenPreview() {
    // Mock data for preview only
    val dummyProducts = listOf(
        Product(1, "Pants", 20.44, 10),
        Product(2, "Shoes", 10.44, 100),
        Product(3, "Hats", 5.90, 30)
    )

    // Minimal fake ViewModel for preview
    val fakeViewModel = object : CashRegisterViewModel() {
        init {
            selectProduct(dummyProducts[1]) // Select "Shoes"
            enterDigit(2) // Quantity = 2
        }

        // Override products to return dummy list
        override val products = kotlinx.coroutines.flow.MutableStateFlow(dummyProducts)
    }

    CashRegisterScreen(viewModel = fakeViewModel, onPay = {})
}

