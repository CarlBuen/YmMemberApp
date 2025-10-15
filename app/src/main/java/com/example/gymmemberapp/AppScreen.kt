package com.example.gymmemberapp

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

@Composable
fun AppScreen(content: @Composable () -> Unit) {
    var selectedIndex by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0A0E21))
    ) {
        // Content area takes all remaining space above bottom bar
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            content()
        }

        // Bottom navigation bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .background(Color(0xFF1E2749)),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomNavItem("Home", 0, selectedIndex) { selectedIndex = it }
            BottomNavItem("Events", 1, selectedIndex) { selectedIndex = it }
            BottomNavItem("Profile", 2, selectedIndex) { selectedIndex = it }
        }
    }
}

@Composable
fun BottomNavItem(label: String, index: Int, selectedIndex: Int, onClick: (Int) -> Unit) {
    val color = if (index == selectedIndex) Color(0xFFFFC107) else Color(0xFFCCCCCC)
    Text(
        text = label,
        color = color,
        modifier = Modifier
            .clickable { onClick(index) }
            .padding(8.dp)
    )
}
