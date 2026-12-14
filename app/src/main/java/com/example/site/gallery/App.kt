package com.example.site.gallery

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("crew-faces", "engine ready=$ok ($message)") }
    }
}
