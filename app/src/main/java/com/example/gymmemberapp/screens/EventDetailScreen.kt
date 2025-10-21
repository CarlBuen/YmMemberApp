package com.example.gymmemberapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter

// Data class for event info
data class Event(
    val title: String,
    val date: String,
    val time: String,
    val details: String,
    val imageUrl: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventsDetailScreen(
    event: Event? = null,
    onBackClick: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF1E88E5).copy(alpha = 0.1f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back",
                                tint = Color(0xFF1E88E5)
                            )
                        }
                    }
                },
                title = { Text("Event Details") },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        }
    ) { innerPadding ->
        if (event == null) {
            // Placeholder when no event data exists yet
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Nothing here yet. Stay tuned for upcoming events!",
                    color = Color.Gray,
                    fontSize = 16.sp
                )
            }
        } else {
            // When event data exists
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
            ) {
                // Event image
                Image(
                    painter = rememberAsyncImagePainter(event.imageUrl),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clip(RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp))
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Event details
                Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                    Text(event.title, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("📅 ${event.date}", color = Color.Gray, fontSize = 14.sp)
                    Text("🕒 ${event.time}", color = Color.Gray, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(event.details, fontSize = 16.sp, lineHeight = 22.sp)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EventsDetailScreenPreview() {
    val sampleEvent = Event(
        title = "Gym Anniversary Celebration",
        date = "October 28, 2025",
        time = "3:00 PM - 6:00 PM",
        details = "Join us for our annual celebration with fun games, raffles, and free training sessions!",
        imageUrl = "https://images.unsplash.com/photo-1554284126-aa88f22d8b74"
    )
    EventsDetailScreen(event = sampleEvent)
}

@Preview(showBackground = true)
@Composable
fun EventsDetailScreenEmptyPreview() {
    EventsDetailScreen(event = null)
}
