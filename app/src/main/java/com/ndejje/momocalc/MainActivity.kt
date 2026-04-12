package com.ndejje.momocalc

import android.icu.util.CurrencyAmount
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerInputChange
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.ndejje.momocalc.ui.theme.MoMoCalculatorAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

        }
    }
}

@Composable
fun BrokenInput() {
    var amount = "0"
    TextField(
        value = amount,
        onValueChange = {amount = it},
        label = {
            Text(stringResource(R.string.enter_amount))
        }
    )
}
@Composable
fun InternalStateInput() {
    var amount by remember { mutableStateOf(value ="50000") }

    TextField(
        value = amount,
        onValueChange = {amount = it},
        label = {
            Text(stringResource(R.string.enter_amount))
        }
    )
}
@Composable
fun HoistedAmountInput (
    amount: String, //allow state to flow in
    onAmountChange: (String) -> Unit, //events or data to flow out
    isError: Boolean = false
) {
    Column() {
        TextField(
            value = amount,
            onValueChange = onAmountChange,
            label = {
                Text(stringResource(R.string.enter_amount))
            },
            supportingText = {
                if (isError) {
                    Text(
                        text = stringResource(R.string.error_numbers_only),
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        )
    }
}
@Preview(showBackground = true, name = "Empty State")
@Composable
fun PreviewEmpty() {
    HoistedAmountInput(amount = "",
        onAmountChange = {})
}
@Preview(showBackground = true, name = "Filled State")
@Composable
fun PreviewFilled() {
    HoistedAmountInput(
        amount = "50000",
        onAmountChange = {})
}
@Preview(showBackground = true, name = "Error State")
@Composable
fun PreviewError() {
    HoistedAmountInput(
        amount = "chelsea",
        onAmountChange = {}, isError = true
    )
}
