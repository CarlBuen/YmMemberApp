package com.example.gymmemberapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun CreateRoutineScreen(modifier: Modifier = Modifier) {
    val today = remember { Calendar.getInstance() }
    val dateFormat = SimpleDateFormat("EEE", Locale.getDefault()) // Mon, Tue, etc.
    val daysOfWeek = remember {
        (0..6).map { i ->
            (today.clone() as Calendar).apply {
                add(Calendar.DAY_OF_WEEK, i - today.get(Calendar.DAY_OF_WEEK) + 1)
            }
        }
    }

    // Placeholder data
    val eventList = listOf("Gym Orientation", "Cardio Session", "Yoga Class")
    val routineList = emptyList<String>() // or sample routines later

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF0A0E21))
            .padding(16.dp)
    ) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(24.dp)) {

            // 🟣 EVENTS SECTION
            item {
                Text(
                    text = "Upcoming Events",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp
                )

                if (eventList.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp)
                            .background(Color(0xFF1E2749), RoundedCornerShape(14.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No events yet",
                            color = Color.White.copy(alpha = 0.7f),
                            fontSize = 16.sp
                        )
                    }
                } else {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(eventList) { event ->
                            Card(
                                modifier = Modifier
                                    .width(220.dp)
                                    .height(100.dp),
                                colors = CardDefaults.cardColors(containerColor = Color(0xFF1E2749)),
                                shape = RoundedCornerShape(16.dp),
                                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                                    Text(
                                        text = event,
                                        color = Color(0xFFFFC107),
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 16.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 🗓️ WEEKLY CALENDAR SECTION
            item {
                Text(
                    text = "This Week",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp
                )

                val todayIndex = daysOfWeek.indexOfFirst {
                    it.get(Calendar.DAY_OF_YEAR) == today.get(Calendar.DAY_OF_YEAR)
                }
                val listState = rememberLazyListState(
                    initialFirstVisibleItemIndex = if (todayIndex != -1) todayIndex else 0
                )

                LazyRow(
                    state = listState,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(daysOfWeek) { day ->
                        val isToday =
                            day.get(Calendar.DAY_OF_YEAR) == today.get(Calendar.DAY_OF_YEAR)

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(
                                modifier = Modifier
                                    .height(65.dp)
                                    .width(if (isToday) 65.dp else 55.dp)
                                    .background(
                                        color = if (isToday) Color(0xFFFFC107) else Color(0xFF1E2749),
                                        shape = RoundedCornerShape(14.dp)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = day.get(Calendar.DATE).toString(),
                                    color = if (isToday) Color.Black else Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp
                                )
                            }
                            Text(
                                text = dateFormat.format(day.time),
                                color = Color.White.copy(alpha = 0.8f),
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }

            // 💪 WORKOUT ROUTINES SECTION
            item {
                Text(
                    text = "Your Routines",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp
                )

                if (routineList.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(160.dp)
                            .background(Color(0xFF1E2749), RoundedCornerShape(16.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No routines created.",
                            color = Color.White.copy(alpha = 0.7f),
                            fontSize = 16.sp
                        )
                    }
                } else {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(routineList) { routine ->
                            Card(
                                modifier = Modifier
                                    .width(220.dp)
                                    .height(160.dp),
                                colors = CardDefaults.cardColors(containerColor = Color(0xFF1E2749)),
                                shape = RoundedCornerShape(16.dp),
                                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                                    Text(
                                        routine,
                                        color = Color(0xFFFFC107),
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 18.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
