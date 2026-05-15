package com.example.jatrenammapride.ui.events

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jatrenammapride.data.models.Event
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventScheduleScreen(
    viewModel: EventViewModel,
    onNavigateBack: () -> Unit,
    onEventClick: (String) -> Unit
) {
    val liveEvents by viewModel.liveEvents.collectAsState()
    val upcomingEvents by viewModel.upcomingEvents.collectAsState()
    val completedEvents by viewModel.completedEvents.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("EVENT SCHEDULE") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { /* TODO */ }) {
                        Icon(Icons.Default.Search, contentDescription = "Search")
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (liveEvents.isNotEmpty()) {
                item { SectionHeader("🔴 LIVE NOW", color = Color.Red) }
                items(liveEvents) { event ->
                    EventCard(event, isLive = true, onClick = { onEventClick(event.id) })
                }
            }

            if (upcomingEvents.isNotEmpty()) {
                item { SectionHeader("⏳ UPCOMING", color = MaterialTheme.colorScheme.primary) }
                items(upcomingEvents) { event ->
                    EventCard(event, isLive = false, onClick = { onEventClick(event.id) })
                }
            }

            if (completedEvents.isNotEmpty()) {
                item { SectionHeader("✅ COMPLETED", color = Color.Gray) }
                items(completedEvents) { event ->
                    EventCard(event, isLive = false, onClick = { onEventClick(event.id) }, isCompleted = true)
                }
            }
        }
    }
}

@Composable
fun SectionHeader(text: String, color: Color) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = text,
            fontWeight = FontWeight.Bold,
            color = color,
            fontSize = 14.sp
        )
        Divider(color = color.copy(alpha = 0.5f), thickness = 1.dp, modifier = Modifier.padding(top = 4.dp))
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventCard(event: Event, isLive: Boolean, onClick: () -> Unit, isCompleted: Boolean = false) {
    val timeFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())
    val startTime = timeFormat.format(Date(event.startTime))
    val endTime = timeFormat.format(Date(event.endTime))

    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (isLive) MaterialTheme.colorScheme.primary.copy(alpha = 0.1f) else MaterialTheme.colorScheme.surface
        ),
        border = if (isLive) CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(MaterialTheme.colorScheme.primary)) else null,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = event.title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isCompleted) Color.Gray else MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.weight(1f))
                if (isLive) {
                    Badge(containerColor = Color.Red) {
                        Text("LIVE", color = Color.White, modifier = Modifier.padding(horizontal = 4.dp))
                    }
                }
            }
            Text(text = event.venue, fontSize = 14.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.DateRange,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = "$startTime - $endTime", fontSize = 14.sp)
                Spacer(modifier = Modifier.width(16.dp))
                Icon(
                    imageVector = Icons.Default.Place,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = "Central Square", fontSize = 14.sp)
            }
        }
    }
}
