package com.sharky.learncompose

import android.os.Bundle
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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

@Preview
@Composable
fun MainScreenPreview() {
    MainScreen()
}

@Composable
fun CalculatorScreen() {
    var input by rememberSaveable { mutableStateOf("0") }

    fun digitClick(symbol: String) {
        input = when (symbol) {
            else -> if (input == "0") symbol else input + symbol
        }
    }

    Scaffold(
        containerColor = Color.Black,
        contentColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Spacer(modifier = Modifier.weight(1f))
            InputScreen(input)
            ButtonBar(customBtnClick = ::digitClick)
        }
    }
}

@Composable
fun InputScreen(input: String) {
    Text(
        text = input,
        fontSize = 60.sp,
        modifier = Modifier
            .fillMaxWidth(),
        textAlign = TextAlign.End
    )
}

@Composable
fun ButtonBar(
    customBtnClick: (String) -> Unit
) {
    Column {
        // < AC % /
        Row {
            CustomButton(
                label = "<",
                modifier = Modifier.weight(1f),
                onClick = customBtnClick,
                containerColor = Color.LightGray
            )

            CustomButton(
                label = "AC",
                modifier = Modifier.weight(1f),
                onClick = customBtnClick,
                containerColor = Color.LightGray
            )

            CustomButton(
                label = "%",
                modifier = Modifier.weight(1f),
                onClick = customBtnClick,
                containerColor = Color.LightGray
            )

            CustomButton(
                label = "/",
                modifier = Modifier.weight(1f),
                onClick = customBtnClick,
                containerColor = CosmicOrange
            )
        }

        // 7 8 9 X
        Row {
            CustomButton(
                label = "7",
                modifier = Modifier.weight(1f),
                onClick = customBtnClick
            )

            CustomButton(
                label = "8",
                modifier = Modifier.weight(1f),
                onClick = customBtnClick
            )

            CustomButton(
                label = "9",
                modifier = Modifier.weight(1f),
                onClick = customBtnClick
            )

            CustomButton(
                label = "X",
                modifier = Modifier.weight(1f),
                onClick = customBtnClick,
                containerColor = CosmicOrange
            )
        }

        // 4 5 6 -
        Row {
            CustomButton(
                label = "4",
                modifier = Modifier.weight(1f),
                onClick = customBtnClick
            )

            CustomButton(
                label = "5",
                modifier = Modifier.weight(1f),
                onClick = customBtnClick
            )

            CustomButton(
                label = "6",
                modifier = Modifier.weight(1f),
                onClick = customBtnClick
            )

            CustomButton(
                label = "-",
                modifier = Modifier.weight(1f),
                onClick = customBtnClick,
                containerColor = CosmicOrange
            )
        }

        // 1 2 3 +
        Row {
            CustomButton(
                label = "1",
                modifier = Modifier.weight(1f),
                onClick = customBtnClick
            )

            CustomButton(
                label = "2",
                modifier = Modifier.weight(1f),
                onClick = customBtnClick
            )

            CustomButton(
                label = "3",
                modifier = Modifier.weight(1f),
                onClick = customBtnClick
            )

            CustomButton(
                label = "+",
                modifier = Modifier.weight(1f),
                onClick = customBtnClick,
                containerColor = CosmicOrange
            )
        }

        // +/- 0 , =
        Row {
            CustomButton(
                label = "+/-",
                modifier = Modifier.weight(1f),
                onClick = customBtnClick
            )

            CustomButton(
                label = "0",
                modifier = Modifier.weight(1f),
                onClick = customBtnClick
            )

            CustomButton(
                label = ",",
                modifier = Modifier.weight(1f),
                onClick = customBtnClick
            )

            CustomButton(
                label = "=",
                modifier = Modifier.weight(1f),
                onClick = customBtnClick,
                containerColor = CosmicOrange
            )
        }
    }
}

@Composable
fun CustomButton(
    label: String,
    modifier: Modifier = Modifier,
    containerColor: Color = Color.DarkGray,
    contentColor: Color = Color.White,
    onClick: (String) -> Unit
) {
    Button(
        onClick = { onClick(label) },
        modifier = modifier
            .padding(3.dp)
            .aspectRatio(1.1f),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor
        )
    ) {
        Text(
            text = label,
            fontSize = 30.sp
        )
    }
}
