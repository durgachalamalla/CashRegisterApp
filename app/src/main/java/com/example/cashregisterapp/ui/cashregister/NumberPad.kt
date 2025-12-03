package com.example.cashregisterapp.ui.cashregister


import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp

@Composable
fun NumberPad(onDigit: (Int) -> Unit, onClear: () -> Unit) {
    val rows = listOf(
        listOf(1, 2, 3),
        listOf(4, 5, 6),
        listOf(7, 8, 9),
        listOf(-1, 0) // -1 represents "C"
    )

    Column {
        rows.forEach { row ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                row.forEach { digit ->
                    val buttonColor = Color(0xFF00BCD4)
                    Button(
                        onClick = {
                            if (digit == -1) onClear() else onDigit(digit)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
                        shape = RectangleShape,
                        modifier = Modifier
                            .padding(4.dp)
                            .weight(1f)
                    ) {
                        Text(if (digit == -1) "C" else digit.toString(), color = Color.Black)
                    }
                }
            }
        }
    }
}
