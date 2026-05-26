package com.example

import android.app.Application
import com.example.model.FirebaseManager
import com.google.android.gms.ads.MobileAds

class LudoApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        FirebaseManager.init(this)
        MobileAds.initialize(this) {}
    }
}
