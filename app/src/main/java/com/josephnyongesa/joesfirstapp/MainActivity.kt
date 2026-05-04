package com.josephnyongesa.joesfirstapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.josephnyongesa.joesfirstapp.navigation.AppNavHost
import com.josephnyongesa.joesfirstapp.ui.theme.JoesFirstAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JoesFirstAppTheme {
                AppNavHost()
            }
        }
    }
}
