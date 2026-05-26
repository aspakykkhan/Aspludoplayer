package com.example.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class MockUser(val id: Int, val name: String, val activeGames: Int, val coinBalance: Int, val isBanned: Boolean)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminScreen(onBack: () -> Unit) {
    val users = remember {
        listOf(
            MockUser(1, "PlayerOne", 2, 5000, false),
            MockUser(2, "LudoKing99", 0, 150, false),
            MockUser(3, "HackerBoy", 0, 99999, true),
            MockUser(4, "Guest_XYZ", 1, 1200, false),
            MockUser(5, "LudoQueen", 5, 14500, false)
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Admin Dashboard") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                StatCard("Total Revenue", "₹ 24,500")
                StatCard("Daily Active", "1,245")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                StatCard("Active Games", "312")
                StatCard("Total Users", "5,118")
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text("User Management", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(users) { user ->
                    UserRow(user)
                }
            }
        }
    }
}

@Composable
fun RowScope.StatCard(title: String, value: String) {
    Card(
        modifier = Modifier.weight(1f).padding(4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, style = MaterialTheme.typography.labelMedium)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun UserRow(user: MockUser) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(text = user.name, fontWeight = FontWeight.Bold)
                Text(text = "Coins: ${user.coinBalance} | Active: ${user.activeGames}", style = MaterialTheme.typography.bodySmall)
            }
            if (user.isBanned) {
                Button(onClick = { /* mock */ }, colors = ButtonDefaults.buttonColors(containerColor = Color.Red)) {
                    Icon(Icons.Filled.CheckCircle, contentDescription = "Unban", modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Unban")
                }
            } else {
                OutlinedButton(onClick = { /* mock */ }) {
                    Icon(Icons.Filled.Block, contentDescription = "Ban", modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Ban")
                }
            }
        }
    }
}
