package com.example.frankcalculadora.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun CalculadorafrankScreen(
    viewModel: CalculadorafrankViewModel = viewModel()
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = viewModel.display.value,
            fontSize = 40.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            textAlign = TextAlign.End,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row {
            CalcButton("C", Color.Red) { viewModel.onClear() }
        }

        Row {
            CalcButton("7") { viewModel.onNumber("7") }
            CalcButton("8") { viewModel.onNumber("8") }
            CalcButton("9") { viewModel.onNumber("9") }
            CalcButton("÷", Color(0xFFFF9800)) { viewModel.onOperation("÷") }
        }

        Row {
            CalcButton("4") { viewModel.onNumber("4") }
            CalcButton("5") { viewModel.onNumber("5") }
            CalcButton("6") { viewModel.onNumber("6") }
            CalcButton("×", Color(0xFFFF9800)) { viewModel.onOperation("×") }
        }

        Row {
            CalcButton("1") { viewModel.onNumber("1") }
            CalcButton("2") { viewModel.onNumber("2") }
            CalcButton("3") { viewModel.onNumber("3") }
            CalcButton("-", Color(0xFFFF9800)) { viewModel.onOperation("-") }
        }

        Row {
            CalcButton("0") { viewModel.onNumber("0") }
            CalcButton(".") { viewModel.onDecimal() }
            CalcButton("=", Color(0xFFFF9800)) { viewModel.onEqual() }
            CalcButton("+", Color(0xFFFF9800)) { viewModel.onOperation("+") }
        }
    }
}

@Composable
fun CalcButton(
    text: String,
    color: Color = Color.DarkGray,
    onClick: () -> Unit
) {
    Button(
        modifier = Modifier
            .padding(4.dp)
            .size(80.dp),
        colors = ButtonDefaults.buttonColors(containerColor = color),
        onClick = onClick
    ) {
        Text(text, fontSize = 20.sp, color = Color.White)
    }
}
