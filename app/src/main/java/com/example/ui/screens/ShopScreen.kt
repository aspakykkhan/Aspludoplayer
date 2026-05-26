package com.example.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.model.AdManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShopScreen(onBack: () -> Unit, onEarnCoins: (Int) -> Unit) {
    var shopItems by remember { mutableStateOf(listOf("1000 Coins", "5000 Coins", "Remove Ads")) }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Shop") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                onClick = {
                    // Simulating ad reward
                    onEarnCoins(500)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Watch Ad for 500 Coins 🪙")
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text("In-App Purchases (Mock)", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(shopItems.size) { index ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(shopItems[index], style = MaterialTheme.typography.bodyLarge)
                            OutlinedButton(onClick = { /* Launch Billing Flow */ }) {
                                Text("Buy")
                            }
                        }
                    }
                }
            }
        }
    }
}
