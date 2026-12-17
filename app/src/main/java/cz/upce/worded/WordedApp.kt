package cz.upce.worded

import android.app.Application
import cz.upce.worded.ui.NightMode

// Při startu aplikace nastaví uložený světlý/tmavý režim
class WordedApp : Application() {
    override fun onCreate() {
        super.onCreate()
        NightMode.applySaved(this)
    }
}
