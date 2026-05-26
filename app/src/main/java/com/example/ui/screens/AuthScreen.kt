package com.example.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.model.AuthManager
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuthScreen(onBack: () -> Unit) {
    val authManager = remember { AuthManager() }
    val scope = rememberCoroutineScope()
    var statusText by remember { mutableStateOf("Not Signed In") }

    LaunchedEffect(Unit) {
        if (!authManager.isReady) {
            statusText = "Firebase not initialized. Add Keys in Secrets."
        } else if (authManager.currentUser != null) {
            statusText = "Logged in as ${authManager.currentUser?.uid}"
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile & Auth") },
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
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(statusText, style = MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = {
                scope.launch {
                    val result = authManager.signInAnonymously()
                    if (result.isSuccess) {
                        statusText = "Logged in successfully as Guest."
                    } else {
                        statusText = "Error: ${result.exceptionOrNull()?.message}"
                    }
                }
            }) {
                Text("Login as Guest")
            }
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedButton(onClick = {
                authManager.signOut()
                statusText = "Signed out."
            }) {
                Text("Sign Out")
            }
        }
    }
}
