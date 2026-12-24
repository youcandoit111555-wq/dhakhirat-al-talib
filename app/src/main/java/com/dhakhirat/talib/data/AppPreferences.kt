package com.dhakhirat.talib.data

import android.content.Context

class AppPreferences(context: Context) {

    private val preferences = context.getSharedPreferences(
        "dhakhirat_settings",
        Context.MODE_PRIVATE
    )

    var isDarkMode: Boolean
        get() = preferences.getBoolean("dark_mode", false)
        set(value) {
            preferences.edit().putBoolean("dark_mode", value).apply()
        }

    var fontSize: String
        get() = preferences.getString("font_size", "medium") ?: "medium"
        set(value) {
            preferences.edit().putString("font_size", value).apply()
        }
}
