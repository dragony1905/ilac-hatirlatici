package com.dragony.ilachatirlatici.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.dragony.ilachatirlatici.ThemeHelper
import com.dragony.ilachatirlatici.data.Settings

/** Seçilen renk temasını her ekrana uygular. */
abstract class BaseActivity : AppCompatActivity() {
    private var appliedColor: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        val key = Settings.colorTheme(this)
        theme.applyStyle(ThemeHelper.overlay(key), true)
        appliedColor = key
        super.onCreate(savedInstanceState)
    }

    override fun onResume() {
        super.onResume()
        if (appliedColor != Settings.colorTheme(this)) recreate()
    }
}
