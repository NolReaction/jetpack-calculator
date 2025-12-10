package com.sharky.learncompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.saveable.rememberSaveable
import com.sharky.learncompose.ui.theme.*


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MainScreen()
        }
    }
}

@Composable
fun MainScreen() {
    CalculatorScreen()
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    MainScreen()
}

@Composable
fun CalculatorScreen() {
    var input by rememberSaveable { mutableStateOf("0") }

    fun onDigitClick(digit: String) {
        input = if (input == "0") digit else input + digit
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Bottom
    ) {
        Text(
            text = input,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            textAlign = TextAlign.End,
            fontSize = 48.sp
        )

        DigitsPad(onDigitClick = { digit -> onDigitClick(digit) })
    }
}


@Composable
fun DigitsPad(
    onDigitClick: (String) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            DigitButton("1", modifier = Modifier.weight(1f)) { onDigitClick("1") }
            DigitButton("2", modifier = Modifier.weight(1f)) { onDigitClick("2") }
            DigitButton("3", modifier = Modifier.weight(1f)) { onDigitClick("3") }
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            DigitButton("4", modifier = Modifier.weight(1f)) { onDigitClick("4") }
            DigitButton("5", modifier = Modifier.weight(1f)) { onDigitClick("5") }
            DigitButton("6", modifier = Modifier.weight(1f)) { onDigitClick("6") }
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            DigitButton("7", modifier = Modifier.weight(1f)) { onDigitClick("7") }
            DigitButton("8", modifier = Modifier.weight(1f)) { onDigitClick("8") }
            DigitButton("9", modifier = Modifier.weight(1f)) { onDigitClick("9") }
        }
    }
}

@Composable
fun DigitButton(
    label: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier.aspectRatio(1.5f),
        shape = RoundedCornerShape(18.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = DarkBlue,      // фон кнопки
            contentColor   = Color.White    // цвет текста
        )
    ) {
        Text(
            text = label,
            fontSize = 24.sp
        )
    }
}
