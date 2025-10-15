package com.example.gymmemberapp

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.example.gymmemberapp.ui.theme.GymMemberAppTheme
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.TextStyle
import java.util.*

@Composable
fun CreateRoutineScreen(onPlusClick: () -> Unit) {
    var monthOffset by remember { mutableStateOf(0) }
    val today = LocalDate.now()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0A0E21))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Full month calendar at the top
        val currentMonth = YearMonth.now().plusMonths(monthOffset.toLong())
        // Month navigation
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "<",
                color = Color.White,
                fontSize = 24.sp,
                modifier = Modifier.clickable { monthOffset -= 1 }
            )
            Text(
                text = "${currentMonth.month.name.lowercase().replaceFirstChar { it.uppercase() }} ${currentMonth.year}",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = ">",
                color = Color.White,
                fontSize = 24.sp,
                modifier = Modifier.clickable { monthOffset += 1 }
            )
        }

        // Day of week headers
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
            DayOfWeek.values().forEach { day ->
                Text(
                    text = day.getDisplayName(TextStyle.SHORT, Locale.getDefault()),
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        // Calendar grid
        val firstDayOfMonth = currentMonth.atDay(1)
        val lastDayOfMonth = currentMonth.atEndOfMonth()
        val firstDayOfGrid = firstDayOfMonth.with(DayOfWeek.MONDAY)
        val lastDayOfGrid = lastDayOfMonth.with(DayOfWeek.SUNDAY)
        val totalDays = mutableListOf<LocalDate>()
        var date = firstDayOfGrid
        while (!date.isAfter(lastDayOfGrid)) {
            totalDays.add(date)
            date = date.plusDays(1)
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(7),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.height(300.dp) // adjust height as needed
        ) {
            items(totalDays) { day ->
                val opacity = when {
                    day.isBefore(firstDayOfMonth) || day.isAfter(lastDayOfMonth) -> 0.45f
                    day.isBefore(today) -> 0.75f
                    else -> 1f
                }
                val textOpacity = if (day.isBefore(firstDayOfMonth) || day.isAfter(lastDayOfMonth)) 0.45f else 1f
                val isToday = day.isEqual(today)
                Box(
                    modifier = Modifier
                        .aspectRatio(1f)
                        .background(
                            color = if (isToday) Color(0xFFFFC107) else Color(0xFF1E2749).copy(alpha = opacity),
                            shape = RoundedCornerShape(8.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = day.dayOfMonth.toString(),
                        color = if (isToday) Color.Black else Color.White.copy(alpha = textOpacity),
                        fontWeight = FontWeight.Bold,
                        fontSize = if (isToday) 20.sp else 14.sp
                    )
                }
            }
        }
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Create Routine",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp
            )
        }

        // Panel with + button
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .background(Color(0xFF1E2749), RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            Button(
                onClick = onPlusClick,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFC107)),
                shape = RoundedCornerShape(50)
            ) {
                Text("+", color = Color.Black, fontSize = 28.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0A0E21)
@Composable
fun CreateRoutineScreenPreview() {
    GymMemberAppTheme {
        CreateRoutineScreen(onPlusClick = {})
    }
}
