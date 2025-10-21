package com.example.gymmemberapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.example.gymmemberapp.ui.theme.GymMemberAppTheme

// Dummy list of workouts with type temp lang to
data class Workout(val name: String, val type: String)

private val dummyWorkouts = listOf(
    Workout("Full Body Blast Sa", "Full"),
    Workout("Morning Yoga Flow lang g", "Core"),
    Workout("Cardio Burn pare", "Lower"),
    Workout("Strength Training na this", "Upper"),
    Workout("Evening Stretch to", "Core"),
    Workout("HIIT Power Session alam mo sa ah", "Upper")
)

@Composable
fun WorkoutsScreen(modifier: Modifier = Modifier) {
    var selectedFilter by remember { mutableStateOf("All") }
    val filters = listOf("All", "Upper Body", "Core", "Lower Body")

    // Filtered workouts
    val filteredWorkouts = dummyWorkouts.filter { workout ->
        when (selectedFilter) {
            "All" -> true
            "Upper Body" -> workout.type == "Upper"
            "Core" -> workout.type == "Core"
            "Lower Body" -> workout.type == "Lower"
            else -> true
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF0A0E21))
            .padding(16.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {

            // Filter Row
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                filters.forEach { filter ->
                    Text(
                        text = filter,
                        color = if (filter == selectedFilter) Color.Black else Color.White,
                        modifier = Modifier
                            .background(
                                color = if (filter == selectedFilter) Color(0xFFFFC107) else Color(0xFF1E2749),
                                shape = RoundedCornerShape(16.dp)
                            )
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                            .clickable { selectedFilter = filter },
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }

            // Workout Panels
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filteredWorkouts) { workout ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                            .border(
                                width = 2.dp,
                                color = Color(0xFFFFC107),
                                shape = RoundedCornerShape(16.dp)
                            ),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E2749)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.fillMaxSize()
                        ) {
                            Text(
                                text = workout.name,
                                color = Color.White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0A0E21)
@Composable
fun WorkoutsScreenPreview() {
    GymMemberAppTheme {
        WorkoutsScreen()
    }
}
