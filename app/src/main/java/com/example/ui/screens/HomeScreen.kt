package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(
    onPlayClick: () -> Unit,
    onAdminClick: () -> Unit,
    onAuthClick: () -> Unit,
    onShopClick: () -> Unit,
    onOnlineClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFFDF8FD)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            
            // Header / Profile
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
                    .padding(top = 32.dp)
                    .clickable { onAuthClick() },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFEADDFF))
                            .border(2.dp, Color(0xFF6750A4), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🎮", fontSize = 20.sp)
                    }
                    Column {
                        Text("PRO PLAYER", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color(0xFF6750A4))
                        Text("Aryan_LudoKing", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF1D1B20))
                    }
                }
                
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(Color(0xFFF3EDF7))
                        .border(1.dp, Color(0xFFE6E0E9), RoundedCornerShape(50))
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(modifier = Modifier.size(12.dp).clip(CircleShape).background(Color(0xFFFACC15)))
                    Text("42,500", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1D1B20))
                }
            }
            
            // Grid content
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Hero: Adapted for existing title text "Ludo Master"
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .shadow(8.dp, RoundedCornerShape(32.dp), spotColor = Color(0x336750A4))
                        .clip(RoundedCornerShape(32.dp))
                        .background(Color(0xFF6750A4))
                        .padding(20.dp)
                ) {
                    Column(verticalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxHeight()) {
                        Column {
                            Text("Ludo Master", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
                            Text("Classic Offline Engine + Modern UI", fontSize = 12.sp, color = Color(0xFFEADDFF), modifier = Modifier.padding(top = 4.dp))
                        }
                        
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(Color(0xFFD0BCFF))
                                .clickable { onOnlineClick() }
                                .padding(horizontal = 16.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Online Multiplayer", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF381E72))
                        }
                    }
                }

                // Row with two bento boxes
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(130.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Play Offline Theme applied to Pass & Play box
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(28.dp))
                            .background(Color(0xFFF3EDF7))
                            .border(1.dp, Color(0xFFE6E0E9), RoundedCornerShape(28.dp))
                            .clickable { onPlayClick() }
                            .padding(16.dp)
                    ) {
                        Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.SpaceBetween) {
                            Box(modifier = Modifier.size(40.dp).clip(RoundedCornerShape(12.dp)).background(Color.White), contentAlignment = Alignment.Center) {
                                Icon(Icons.Filled.PlayArrow, contentDescription = "Play", tint = Color(0xFF6750A4))
                            }
                            Column {
                                Text("Play Offline", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1D1B20))
                                Text("Local match (2-4)", fontSize = 11.sp, color = Color(0xFF49454F))
                            }
                        }
                    }

                    // Admin Panel Theme applied to Private Room Box
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(28.dp))
                            .background(Color(0xFFE8DEF8))
                            .border(1.dp, Color(0xFFD0BCFF), RoundedCornerShape(28.dp))
                            .clickable { onAdminClick() }
                            .padding(16.dp)
                    ) {
                        Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.SpaceBetween) {
                            Box(modifier = Modifier.size(40.dp).clip(RoundedCornerShape(12.dp)).background(Color.White), contentAlignment = Alignment.Center) {
                                Icon(Icons.Filled.AdminPanelSettings, contentDescription = "Admin", tint = Color(0xFF6750A4))
                            }
                            Column {
                                Text("Admin Panel", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1D1B20))
                                Text("Manage system", fontSize = 11.sp, color = Color(0xFF49454F))
                            }
                        }
                    }
                }

                // Row with extra bento items
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(modifier = Modifier.weight(1f).fillMaxHeight().clip(RoundedCornerShape(28.dp)).background(Color(0xFFFFF1F1)).border(1.dp, Color(0xFFF9DEDC), RoundedCornerShape(28.dp)).padding(16.dp)) {
                        Column(verticalArrangement = Arrangement.Center, modifier = Modifier.fillMaxHeight()) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Tournaments", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFFB3261E))
                            }
                            Text("Win 10k Coins", fontSize = 10.sp, color = Color(0xFF8C1D18), modifier = Modifier.padding(top = 4.dp))
                        }
                    }
                    Column(modifier = Modifier.weight(1f).fillMaxHeight(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(modifier = Modifier.weight(1f).fillMaxWidth().clip(RoundedCornerShape(24.dp)).background(Color(0xFFFDF8FD)).border(1.dp, Color(0xFFE6E0E9), RoundedCornerShape(24.dp)).padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text("🤖", fontSize = 14.sp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Vs CPU", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1D1B20))
                        }
                    }
                }
            }

            // Daily Mission
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 16.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color.White)
                    .border(1.dp, Color(0xFFE6E0E9), RoundedCornerShape(24.dp))
                    .padding(12.dp)
            ) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(40.dp).clip(RoundedCornerShape(12.dp)).background(Color(0xFFFEF7FF)).border(1.dp, Color(0xFFE6E0E9), RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
                            Text("🎯")
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text("Daily Mission", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1D1B20))
                            Text("Win 2 Online games today", fontSize = 10.sp, color = Color(0xFF49454F))
                        }
                    }
                }
            }

            // Bottom Nav
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .background(Color(0xFFF7F2FA))
                    .padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(top = 8.dp)) {
                    Box(modifier = Modifier.clip(RoundedCornerShape(50)).background(Color(0xFFE8DEF8)).padding(horizontal = 20.dp, vertical = 6.dp)) {
                        Text("🏠")
                    }
                    Text("Home", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1D1B20), modifier = Modifier.padding(top = 4.dp))
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(top = 8.dp).clickable { onShopClick() }) {
                    Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)) {
                        Text("🛍️")
                    }
                    Text("Shop", fontSize = 12.sp, fontWeight = FontWeight.Medium, color = Color(0xFF1D1B20).copy(alpha = 0.5f), modifier = Modifier.padding(top = 4.dp))
                }
                 Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(top = 8.dp)) {
                    Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)) {
                        Text("👥")
                    }
                    Text("Friends", fontSize = 12.sp, fontWeight = FontWeight.Medium, color = Color(0xFF1D1B20).copy(alpha = 0.5f), modifier = Modifier.padding(top = 4.dp))
                }
                 Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(top = 8.dp)) {
                    Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)) {
                        Text("⚙️")
                    }
                    Text("Settings", fontSize = 12.sp, fontWeight = FontWeight.Medium, color = Color(0xFF1D1B20).copy(alpha = 0.5f), modifier = Modifier.padding(top = 4.dp))
                }
            }
        }
    }
}
