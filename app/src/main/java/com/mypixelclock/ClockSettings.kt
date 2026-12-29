package com.mypixelclock

import android.content.Context

data class ClockSettings(
    val dark: Boolean = true,
    val showDate: Boolean = true,
    val use24: Boolean = true,
    val fontSize: Float = 42f
) {
    val timePattern get() = if (use24) "HH:mm" else "h:mm a"

    fun save(context: Context) = prefs(context).edit()
        .putBoolean("dark", dark)
        .putBoolean("showDate", showDate)
        .putBoolean("use24", use24)
        .putFloat("fontSize", fontSize)
        .apply()

    companion object {
        private fun prefs(context: Context) =
            context.getSharedPreferences("clock", Context.MODE_PRIVATE)

        fun load(context: Context) = prefs(context).run {
            ClockSettings(
                getBoolean("dark", true),
                getBoolean("showDate", true),
                getBoolean("use24", true),
                getFloat("fontSize", 42f)
            )
        }
    }
}
