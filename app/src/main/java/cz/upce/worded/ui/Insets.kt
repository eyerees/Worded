package cz.upce.worded.ui

import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// Odsadí obsah od stavového řádku, navigační lišty, výřezu displeje a klávesnice
// (od Androidu 15 se aplikace s targetSdk 35 vykresluje přes celý displej)
fun View.addSystemBarsPadding() {
    val start = paddingLeft
    val top = paddingTop
    val end = paddingRight
    val bottom = paddingBottom
    ViewCompat.setOnApplyWindowInsetsListener(this) { view, windowInsets ->
        val insets = windowInsets.getInsets(
            WindowInsetsCompat.Type.systemBars() or
                WindowInsetsCompat.Type.displayCutout() or
                WindowInsetsCompat.Type.ime()
        )
        view.setPadding(start + insets.left, top + insets.top, end + insets.right, bottom + insets.bottom)
        windowInsets
    }
}
