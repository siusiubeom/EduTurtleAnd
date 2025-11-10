package com.rise.eduturtle

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class EduturtleApplication: Application() {
    override fun onCreate() {
        super.onCreate()
    }
}