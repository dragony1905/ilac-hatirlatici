package com.dragony.ilachatirlatici.ui

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings as AndroidSettings
import android.view.LayoutInflater
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.content.ContextCompat
import androidx.core.os.LocaleListCompat
import androidx.core.widget.doAfterTextChanged
import com.dragony.ilachatirlatici.LocaleHelper
import com.dragony.ilachatirlatici.R
import com.dragony.ilachatirlatici.ThemeHelper
import com.dragony.ilachatirlatici.alarm.Notifier
import com.dragony.ilachatirlatici.alarm.Scheduler
import com.dragony.ilachatirlatici.data.Settings
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import com.google.android.material.textfield.TextInputEditText

class SettingsActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)
        findViewById<MaterialToolbar>(R.id.toolbar).setNavigationOnClickListener { finish() }

        choices(
            findViewById(R.id.group_lang),
            listOf("" to getString(R.string.lang_system), "tr" to "Türkçe", "en" to "English"),
            Settings.language(this)
        ) { lang ->
            if (lang == Settings.language(this)) return@choices
            Settings.setLanguage(this, lang)
            Notifier.createChannels(LocaleHelper.wrap(this))
            AppCompatDelegate.setApplicationLocales(
                if (lang.isBlank()) LocaleListCompat.getEmptyLocaleList()
                else LocaleListCompat.forLanguageTags(lang)
            )
        }

        choices(
            findViewById(R.id.group_theme_mode),
            listOf(
                "system" to getString(R.string.theme_system),
                "light" to getString(R.string.theme_light),
                "dark" to getString(R.string.theme_dark),
            ),
            Settings.themeMode(this)
        ) { mode ->
            if (mode == Settings.themeMode(this)) return@choices
            Settings.setThemeMode(this, mode)
            ThemeHelper.applyNightMode(this)
        }

        val colorGroup = findViewById<ChipGroup>(R.id.group_color)
        choices(
            colorGroup,
            ThemeHelper.colorThemes.map { it to getString(ThemeHelper.label(it)) },
            Settings.colorTheme(this)
        ) { key ->
            if (key == Settings.colorTheme(this)) return@choices
            Settings.setColorTheme(this, key)
            recreate()
        }
        ThemeHelper.colorThemes.forEachIndexed { i, key ->
            (colorGroup.getChildAt(i) as? Chip)?.apply {
                chipIcon = ContextCompat.getDrawable(this@SettingsActivity, R.drawable.bg_circle)
                chipIconTint = android.content.res.ColorStateList.valueOf(ThemeHelper.swatch(key))
                isChipIconVisible = true
            }
        }

        choices(
            findViewById(R.id.group_snooze),
            listOf(5, 10, 15, 30).map { it to getString(R.string.minutes_n, it) },
            Settings.snoozeMinutes(this)
        ) { Settings.setSnoozeMinutes(this, it) }

        choices(
            findViewById(R.id.group_missed),
            listOf(30, 60, 120, 240).map { it to getString(R.string.minutes_n, it) },
            Settings.missedAfterMinutes(this)
        ) { Settings.setMissedAfterMinutes(this, it) }

        choices(
            findViewById(R.id.group_stock),
            listOf(3, 5, 10, 15).map { it to getString(R.string.pieces_n, it) },
            Settings.lowStock(this)
        ) { Settings.setLowStock(this, it) }

        val family = findViewById<TextInputEditText>(R.id.family)
        family.setText(Settings.familyName(this))
        family.doAfterTextChanged { Settings.setFamilyName(this, it?.toString().orEmpty()) }

        findViewById<MaterialButton>(R.id.btn_notif).setOnClickListener {
            startActivity(
                Intent(AndroidSettings.ACTION_APP_NOTIFICATION_SETTINGS)
                    .putExtra(AndroidSettings.EXTRA_APP_PACKAGE, packageName)
            )
        }
        val exactBtn = findViewById<MaterialButton>(R.id.btn_exact)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
            exactBtn.setOnClickListener {
                startActivity(
                    Intent(AndroidSettings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM, Uri.parse("package:$packageName"))
                )
            }
        } else {
            exactBtn.visibility = android.view.View.GONE
        }
        findViewById<MaterialButton>(R.id.btn_app).setOnClickListener {
            startActivity(
                Intent(AndroidSettings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.parse("package:$packageName"))
            )
        }
        findViewById<MaterialButton>(R.id.btn_test).setOnClickListener {
            if (Notifier.canNotify(this)) {
                Notifier.showTest(this)
            } else {
                Toast.makeText(this, R.string.banner_notif_off, Toast.LENGTH_LONG).show()
            }
        }

        val version = try {
            packageManager.getPackageInfo(packageName, 0).versionName
        } catch (e: Exception) { "" }
        findViewById<TextView>(R.id.about).text = getString(R.string.about_text, version)
    }

    override fun onResume() {
        super.onResume()
        val ok = ContextCompat.getColor(this, R.color.status_taken)
        val bad = ContextCompat.getColor(this, R.color.status_missed)
        val notif = findViewById<TextView>(R.id.status_notif)
        val canNotify = Notifier.canNotify(this)
        notif.setText(if (canNotify) R.string.status_notif_on else R.string.status_notif_off)
        notif.setTextColor(if (canNotify) ok else bad)
        val exact = findViewById<TextView>(R.id.status_exact)
        val canExact = Scheduler.canExact(this)
        exact.setText(if (canExact) R.string.status_exact_on else R.string.status_exact_off)
        exact.setTextColor(if (canExact) ok else bad)
        if (canExact) Scheduler.rescheduleAll(this)
    }

    private fun <T> choices(group: ChipGroup, options: List<Pair<T, String>>, selected: T, onPick: (T) -> Unit) {
        group.removeAllViews()
        options.forEach { (value, label) ->
            val chip = LayoutInflater.from(this).inflate(R.layout.chip_filter, group, false) as Chip
            chip.id = android.view.View.generateViewId()
            chip.text = label
            chip.isChecked = value == selected
            chip.setOnCheckedChangeListener { _, checked -> if (checked) onPick(value) }
            group.addView(chip)
        }
    }
}
