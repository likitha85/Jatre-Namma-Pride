package com.example.jatrenammapride.ui.safety

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SafetyHubScreen(onNavigateBack: () -> Unit) {
    val context = LocalContext.current
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("SAFETY HUB") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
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
            item {
                Text("🚨 EMERGENCY CONTACTS", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.Red)
            }
            
            item {
                EmergencyCard("AMBULANCE", "108", onCall = {
                    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:108"))
                    context.startActivity(intent)
                })
            }
            
            item {
                EmergencyCard("POLICE", "100", onCall = {
                    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:100"))
                    context.startActivity(intent)
                })
            }
            
            item {
                Text("🏥 FIRST AID POSTS", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = MaterialTheme.colorScheme.primary)
            }
            
            item {
                LocationCard("Main First Aid Post", "📍 Near Main Entrance", "Open 24 hours")
            }
            
            item {
                LocationCard("North First Aid Post", "📍 Near Food Stalls", "10 AM - 10 PM")
            }
            
            item {
                Text("🅿️ PARKING ZONES", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = MaterialTheme.colorScheme.primary)
            }
            
            item {
                LocationCard("Two-Wheeler Parking", "📍 East Side", "Capacity: 500 vehicles")
            }
            
            item {
                LocationCard("Car Parking", "📍 School Ground", "Capacity: 200 vehicles")
            }
            
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.05f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("⚠️ SAFETY GUIDELINES", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("• Stay hydrated\n• Keep children close\n• Use designated paths\n• Report suspicious activity", fontSize = 14.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun EmergencyCard(title: String, number: String, onCall: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text(number, fontSize = 18.sp, color = Color.Red, fontWeight = FontWeight.Bold)
            }
            Button(onClick = onCall, colors = ButtonDefaults.buttonColors(containerColor = Color.Red)) {
                Icon(Icons.Default.Phone, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("CALL")
            }
        }
    }
}

@Composable
fun LocationCard(title: String, location: String, info: String) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, fontWeight = FontWeight.Bold)
            Text(location, fontSize = 14.sp, color = Color.Gray)
            Text(info, fontSize = 12.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedButton(onClick = { /* TODO: Open Maps */ }, modifier = Modifier.fillMaxWidth()) {
                Icon(Icons.Default.Place, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("NAVIGATE")
            }
        }
    }
}
