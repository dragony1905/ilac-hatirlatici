package com.dragony.ilachatirlatici

import android.content.Context
import androidx.appcompat.app.AppCompatDelegate
import com.dragony.ilachatirlatici.data.Settings

object ThemeHelper {
    /** Renk temaları: anahtar, ad, örnek renk */
    val colorThemes = listOf("teal", "ocean", "lavender", "rose", "sunset")

    fun overlay(key: String): Int = when (key) {
        "ocean" -> R.style.ThemeOverlay_Ilac_Ocean
        "lavender" -> R.style.ThemeOverlay_Ilac_Lavender
        "rose" -> R.style.ThemeOverlay_Ilac_Rose
        "sunset" -> R.style.ThemeOverlay_Ilac_Sunset
        else -> R.style.ThemeOverlay_Ilac_Teal
    }

    fun label(key: String): Int = when (key) {
        "ocean" -> R.string.color_ocean
        "lavender" -> R.string.color_lavender
        "rose" -> R.string.color_rose
        "sunset" -> R.string.color_sunset
        else -> R.string.color_teal
    }

    fun swatch(key: String): Int = when (key) {
        "ocean" -> 0xFF2563EB.toInt()
        "lavender" -> 0xFF7C3AED.toInt()
        "rose" -> 0xFFE11D48.toInt()
        "sunset" -> 0xFFEA580C.toInt()
        else -> 0xFF0D9488.toInt()
    }

    fun applyNightMode(ctx: Context) {
        AppCompatDelegate.setDefaultNightMode(
            when (Settings.themeMode(ctx)) {
                "light" -> AppCompatDelegate.MODE_NIGHT_NO
                "dark" -> AppCompatDelegate.MODE_NIGHT_YES
                else -> AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
            }
        )
    }
}
