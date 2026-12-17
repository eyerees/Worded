package cz.upce.worded.ui

import android.content.Context
import android.content.res.Configuration
import androidx.appcompat.app.AppCompatDelegate

// Přepínání světlého a tmavého režimu, volba se ukládá do SharedPreferences
object NightMode {

    private const val PREFS = "settings"
    private const val KEY_MODE = "night_mode"

    // Nastaví režim uložený při minulém spuštění (bez uložené volby se řídí systémem)
    fun applySaved(context: Context) {
        val mode = prefs(context).getInt(KEY_MODE, AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
        AppCompatDelegate.setDefaultNightMode(mode)
    }

    fun isNight(context: Context): Boolean {
        val uiMode = context.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
        return uiMode == Configuration.UI_MODE_NIGHT_YES
    }

    // Přepne na opačný režim, než jaký je zrovna zapnutý. Aktivita se znovu vytvoří,
    // ale ViewModel zůstane, takže rozehraná hra se neztratí.
    fun toggle(context: Context) {
        val mode = if (isNight(context)) {
            AppCompatDelegate.MODE_NIGHT_NO
        } else {
            AppCompatDelegate.MODE_NIGHT_YES
        }
        prefs(context).edit().putInt(KEY_MODE, mode).apply()
        AppCompatDelegate.setDefaultNightMode(mode)
    }

    private fun prefs(context: Context) =
        context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
}
