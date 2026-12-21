package com.hotelasv.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val HotelGreen = Color(0xFF167A45)
private val PaleGreen = Color(0xFFEAF5EE)
private val Ink = Color(0xFF183328)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { HotelAsvApp() }
    }
}

private data class MenuItem(val title: String, val subtitle: String, val icon: ImageVector)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HotelAsvApp() {
    var selected by remember { mutableStateOf("Dashboard") }
    val menu = listOf(
        MenuItem("New Bill", "Create an order", Icons.Default.ReceiptLong),
        MenuItem("Food Items", "Manage menu", Icons.Default.RestaurantMenu),
        MenuItem("Customers", "Customer details", Icons.Default.People),
        MenuItem("Order History", "Previous bills", Icons.Default.History),
        MenuItem("Reports", "Sales summary", Icons.Default.BarChart),
        MenuItem("Settings", "Hotel preferences", Icons.Default.Settings)
    )
    MaterialTheme(colorScheme = lightColorScheme(primary = HotelGreen, secondary = Color(0xFF4E936C))) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text("HOTEL ASV", fontWeight = FontWeight.ExtraBold,
                                color = HotelGreen, letterSpacing = 1.5.sp)
                            Text("Billing & Management", fontSize = 12.sp, color = Color.Gray)
                        }
                    },
                    actions = {
                        IconButton(onClick = { selected = "Settings" }) {
                            Icon(Icons.Default.Settings, contentDescription = "Settings", tint = HotelGreen)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
                )
            },
            containerColor = Color(0xFFF6F9F7)
        ) { padding ->
            Column(Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
                Text("Good day!", fontSize = 25.sp, fontWeight = FontWeight.Bold, color = Ink)
                Text("Here is your hotel overview.", color = Color.Gray)
                Spacer(Modifier.height(18.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    SummaryCard("Today's Sales", "₹0.00", Modifier.weight(1f))
                    SummaryCard("Total Orders", "0", Modifier.weight(1f))
                }
                Spacer(Modifier.height(22.dp))
                Text("Quick actions", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Ink)
                Spacer(Modifier.height(10.dp))
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    items(menu) { item ->
                        ElevatedCard(
                            onClick = { selected = item.title },
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.elevatedCardColors(containerColor = Color.White),
                            modifier = Modifier.height(132.dp)
                        ) {
                            Column(Modifier.fillMaxSize().padding(14.dp),
                                verticalArrangement = Arrangement.SpaceBetween) {
                                Box(Modifier.size(42.dp).background(PaleGreen, RoundedCornerShape(13.dp)),
                                    contentAlignment = Alignment.Center) {
                                    Icon(item.icon, contentDescription = null, tint = HotelGreen)
                                }
                                Column {
                                    Text(item.title, fontWeight = FontWeight.Bold, color = Ink)
                                    Text(item.subtitle, fontSize = 11.sp, color = Color.Gray)
                                }
                            }
                        }
                    }
                }
                if (selected != "Dashboard") {
                    AlertDialog(
                        onDismissRequest = { selected = "Dashboard" },
                        title = { Text(selected) },
                        text = { Text("This module is planned for the next implementation milestone.") },
                        confirmButton = {
                            TextButton(onClick = { selected = "Dashboard" }) { Text("OK") }
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun SummaryCard(title: String, value: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier, shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = HotelGreen)) {
        Column(Modifier.padding(16.dp)) {
            Text(title, color = Color.White.copy(alpha = 0.85f), fontSize = 12.sp)
            Spacer(Modifier.height(8.dp))
            Text(value, color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
        }
    }
}
