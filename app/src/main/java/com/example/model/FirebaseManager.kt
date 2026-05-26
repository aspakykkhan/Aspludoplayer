package com.example.model

import android.content.Context
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseOptions
import com.example.BuildConfig

object FirebaseManager {
    var isInitialized = false
        private set

    fun init(context: Context) {
        val apiKey = BuildConfig.FIREBASE_API_KEY
        val appId = BuildConfig.FIREBASE_APP_ID
        val dbUrl = BuildConfig.FIREBASE_DB_URL
        val projectId = BuildConfig.FIREBASE_PROJECT_ID

        if (apiKey.isNotBlank() && appId.isNotBlank() && projectId.isNotBlank()) {
            val options = FirebaseOptions.Builder()
                .setApiKey(apiKey)
                .setApplicationId(appId)
                .setDatabaseUrl(dbUrl.ifBlank { null })
                .setProjectId(projectId)
                .build()
            
            try {
                FirebaseApp.initializeApp(context, options)
                isInitialized = true
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
