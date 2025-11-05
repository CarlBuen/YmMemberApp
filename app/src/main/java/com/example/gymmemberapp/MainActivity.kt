package com.example.gymmemberapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.gymmemberapp.screens.HomeScreen
import com.example.gymmemberapp.screens.OnboardingScreen
import com.example.gymmemberapp.ui.theme.GymMemberAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GymMemberAppTheme {
                HomeScreen()
            }
        }
    }
}
