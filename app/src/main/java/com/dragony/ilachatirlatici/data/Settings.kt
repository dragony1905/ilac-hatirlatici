package com.dragony.ilachatirlatici.data

import android.content.Context

object Settings {
    private const val PREFS = "ilac_settings"

    private fun p(ctx: Context) =
        ctx.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    /** "" = sistem dili, "tr" ya da "en" */
    fun language(ctx: Context): String = p(ctx).getString("lang", "") ?: ""
    fun setLanguage(ctx: Context, v: String) = p(ctx).edit().putString("lang", v).apply()

    fun snoozeMinutes(ctx: Context): Int = p(ctx).getInt("snooze", 10)
    fun setSnoozeMinutes(ctx: Context, v: Int) = p(ctx).edit().putInt("snooze", v).apply()

    /** Doz saati geçtikten kaç dakika sonra "kaçırıldı" sayılsın */
    fun missedAfterMinutes(ctx: Context): Int = p(ctx).getInt("missed", 60)
    fun setMissedAfterMinutes(ctx: Context, v: Int) = p(ctx).edit().putInt("missed", v).apply()

    fun lowStock(ctx: Context): Int = p(ctx).getInt("low_stock", 5)
    fun setLowStock(ctx: Context, v: Int) = p(ctx).edit().putInt("low_stock", v).apply()

    /** "system", "light" ya da "dark" */
    fun themeMode(ctx: Context): String = p(ctx).getString("theme_mode", "system") ?: "system"
    fun setThemeMode(ctx: Context, v: String) = p(ctx).edit().putString("theme_mode", v).apply()

    /** "teal", "ocean", "lavender", "rose" ya da "sunset" */
    fun colorTheme(ctx: Context): String = p(ctx).getString("color_theme", "teal") ?: "teal"
    fun setColorTheme(ctx: Context, v: String) = p(ctx).edit().putString("color_theme", v).apply()

    /** Kaçırılan dozda haber verilecek kişinin adı (ör. "Annem"). Boşsa özellik kapalı. */
    fun familyName(ctx: Context): String = p(ctx).getString("family", "") ?: ""
    fun setFamilyName(ctx: Context, v: String) = p(ctx).edit().putString("family", v.trim()).apply()
}
