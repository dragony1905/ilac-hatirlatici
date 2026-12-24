package com.dragony.ilachatirlatici

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import com.dragony.ilachatirlatici.alarm.Notifier
import com.dragony.ilachatirlatici.alarm.Scheduler
import com.dragony.ilachatirlatici.data.Settings

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        val lang = Settings.language(this)
        if (lang.isNotBlank() && AppCompatDelegate.getApplicationLocales().isEmpty) {
            AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(lang))
        }
        ThemeHelper.applyNightMode(this)
        Notifier.createChannels(LocaleHelper.wrap(this))
        Scheduler.rescheduleAll(this)
    }
}
