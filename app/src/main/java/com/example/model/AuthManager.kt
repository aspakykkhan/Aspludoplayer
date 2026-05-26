package com.example.model

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.tasks.await

class AuthManager {
    val isReady: Boolean
        get() = FirebaseManager.isInitialized

    val currentUser: FirebaseUser?
        get() = if (isReady) FirebaseAuth.getInstance().currentUser else null

    suspend fun signInAnonymously(): Result<Boolean> {
        if (!isReady) return Result.failure(Exception("Firebase not configured. Check Secrets."))
        return try {
            FirebaseAuth.getInstance().signInAnonymously().await()
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    fun signOut() {
        if (isReady) {
            FirebaseAuth.getInstance().signOut()
        }
    }
}
