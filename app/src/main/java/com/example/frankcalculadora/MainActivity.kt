package com.example.frankcalculadora

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.frankcalculadora.presentation.CalculadorafrankScreen
import com.example.frankcalculadora.ui.theme.FrankcalculadoraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FrankcalculadoraTheme {
                CalculadorafrankScreen()
            }
        }
    }
}
