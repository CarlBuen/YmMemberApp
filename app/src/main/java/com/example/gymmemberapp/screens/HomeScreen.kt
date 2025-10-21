package com.example.gymmemberapp.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.*
import androidx.compose.foundation.ExperimentalFoundationApi

// Theme colors
private val BG = Color(0xFF0A0E21)
private val PANEL = Color(0xFF1E2749)
private val ACCENT = Color(0xFFFFC107)

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeScreen(
    events: List<String> = emptyList(),
    routines: List<String> = emptyList()
) {
    val topPadding = 80.dp

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BG)
            .padding(horizontal = 20.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = topPadding),
            verticalArrangement = Arrangement.spacedBy(22.dp)
        ) {
            SectionHeader(title = "Upcoming Events")
            EventsCarousel(events = events, pagerHeight = 160.dp, cardWidth = 260.dp, contentPadding = 36.dp)

            SectionHeader(title = "This Week")
            WeeklyCalendar()

            SectionHeader(title = "Your Routines")
            RoutinesSection(routines = routines)
        }
    }
}

@Composable
private fun SectionHeader(title: String) {
    Text(
        text = title,
        color = Color.White,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp
    )
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun EventsCarousel(
    events: List<String>,
    pagerHeight: androidx.compose.ui.unit.Dp,
    cardWidth: androidx.compose.ui.unit.Dp,
    contentPadding: androidx.compose.ui.unit.Dp
) {
    if (events.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(pagerHeight)
                .clip(RoundedCornerShape(16.dp))
                .border(BorderStroke(1.dp, ACCENT), RoundedCornerShape(16.dp))
                .background(PANEL),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "No events yet",
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 16.sp
            )
        }
        return
    }

    val pagerState = rememberPagerState(pageCount = { events.size })

    LaunchedEffect(pagerState) {
        while (true) {
            delay(2500)
            val next = (pagerState.currentPage + 1) % events.size
            pagerState.animateScrollToPage(next)
        }
    }

    HorizontalPager(
        state = pagerState,
        contentPadding = PaddingValues(horizontal = contentPadding),
        pageSpacing = 12.dp,
        modifier = Modifier
            .fillMaxWidth()
            .height(pagerHeight)
    ) { page ->
        val pageOffset = (pagerState.currentPage - page) + pagerState.currentPageOffsetFraction
        val absOffset = kotlin.math.abs(pageOffset)
        val scale = 1f - 0.12f * absOffset
        val alpha = 0.9f - 0.25f * absOffset

        Card(
            modifier = Modifier
                .width(cardWidth)
                .graphicsLayer {
                    this.scaleX = scale
                    this.scaleY = scale
                    this.alpha = alpha
                },
            colors = CardDefaults.cardColors(containerColor = PANEL),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = events[page],
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
    }
}

@Composable
private fun WeeklyCalendar() {
    val today = LocalDate.now()
    val startOfWeek = today.with(java.time.DayOfWeek.MONDAY)
    val days = (0..6).map { startOfWeek.plusDays(it.toLong()) }
    val dayWidth = 56.dp
    val lazyState = rememberLazyListState(initialFirstVisibleItemIndex = 0)
    val todayIndex = days.indexOf(today).coerceAtLeast(0)

    LaunchedEffect(Unit) {
        val target = (todayIndex - 3).coerceIn(0, days.size - 7)
        lazyState.animateScrollToItem(target)
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(92.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(PANEL)
            .padding(vertical = 10.dp)
    ) {
        LazyRow(
            state = lazyState,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(horizontal = 8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            itemsIndexed(days) { _, day ->
                val isToday = day == today
                val textAlpha = if (isToday) 1f else 0.85f
                Column(
                    modifier = Modifier
                        .width(dayWidth)
                        .height(72.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(if (isToday) ACCENT else PANEL)
                        .border(
                            width = if (isToday) 2.dp else 0.dp,
                            color = if (isToday) Color.Black.copy(alpha = 0.08f) else Color.Transparent,
                            shape = RoundedCornerShape(10.dp)
                        )
                        .padding(vertical = 6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = day.dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.getDefault()),
                        fontSize = 12.sp,
                        color = if (isToday) Color.Black else Color.White.copy(alpha = textAlpha),
                        fontWeight = if (isToday) FontWeight.Bold else FontWeight.Medium
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = day.dayOfMonth.toString(),
                        fontSize = if (isToday) 18.sp else 15.sp,
                        color = if (isToday) Color.Black else Color.White.copy(alpha = textAlpha),
                        fontWeight = if (isToday) FontWeight.Bold else FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

@Composable
private fun RoutinesSection(routines: List<String>) {
    if (routines.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(110.dp)
                .clip(RoundedCornerShape(14.dp))
                .border(BorderStroke(1.dp, ACCENT), RoundedCornerShape(14.dp))
                .background(PANEL),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("No routines created", color = Color.White.copy(alpha = 0.85f), fontSize = 16.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Card(
                    shape = RoundedCornerShape(50),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = ACCENT),
                    modifier = Modifier.size(44.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text("+", color = Color.Black, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    } else {
        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(routines) { r ->
                Card(
                    modifier = Modifier
                        .width(220.dp)
                        .height(110.dp)
                        .clip(RoundedCornerShape(14.dp)),
                    colors = CardDefaults.cardColors(containerColor = PANEL),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(r, color = Color.White, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}

// ===== PREVIEW =====
@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen(
        events = listOf("Yoga Class", "Cardio Blast", "Strength Training"),
        routines = listOf("Morning Stretch", "HIIT Routine", "Evening Yoga")
    )
}
