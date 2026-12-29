package com.mypixelclock.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.os.Bundle
import android.util.TypedValue
import android.view.View
import android.widget.RemoteViews
import com.mypixelclock.ClockSettings
import com.mypixelclock.MainActivity
import com.mypixelclock.R

class ClockWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        ids.forEach { update(context, manager, it) }
    }

    override fun onAppWidgetOptionsChanged(
        context: Context, manager: AppWidgetManager, id: Int, options: Bundle
    ) = update(context, manager, id)

    companion object {
        fun updateAll(context: Context) {
            val manager = AppWidgetManager.getInstance(context)
            manager.getAppWidgetIds(ComponentName(context, ClockWidgetProvider::class.java))
                .forEach { update(context, manager, it) }
        }

        private fun update(context: Context, manager: AppWidgetManager, id: Int) {
            val s = ClockSettings.load(context)
            val views = RemoteViews(context.packageName, R.layout.widget_clock)

            views.setCharSequence(R.id.widget_time, "setFormat12Hour", s.timePattern)
            views.setCharSequence(R.id.widget_time, "setFormat24Hour", s.timePattern)
            views.setViewVisibility(R.id.widget_date, if (s.showDate) View.VISIBLE else View.GONE)

            views.setTextColor(R.id.widget_time, if (s.dark) 0xFFFFFFFF.toInt() else 0xFF17191D.toInt())
            views.setTextColor(R.id.widget_date, if (s.dark) 0xCCFFFFFF.toInt() else 0xCC17191D.toInt())
            views.setInt(
                R.id.widget_root, "setBackgroundResource",
                if (s.dark) R.drawable.widget_background else R.drawable.widget_background_light
            )
            views.setTextViewTextSize(
                R.id.widget_time, TypedValue.COMPLEX_UNIT_SP, fittedSize(context, manager, id, s)
            )

            val open = PendingIntent.getActivity(
                context, 0, Intent(context, MainActivity::class.java),
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            views.setOnClickPendingIntent(R.id.widget_root, open)
            manager.updateAppWidget(id, views)
        }

        /** Shrinks the chosen size so the time is not clipped in a small widget. */
        private fun fittedSize(
            context: Context, manager: AppWidgetManager, id: Int, s: ClockSettings
        ): Float {
            val o = manager.getAppWidgetOptions(id)
            val portrait = context.resources.configuration.orientation == Configuration.ORIENTATION_PORTRAIT
            val w = o.getInt(
                if (portrait) AppWidgetManager.OPTION_APPWIDGET_MIN_WIDTH
                else AppWidgetManager.OPTION_APPWIDGET_MAX_WIDTH
            )
            val h = o.getInt(
                if (portrait) AppWidgetManager.OPTION_APPWIDGET_MAX_HEIGHT
                else AppWidgetManager.OPTION_APPWIDGET_MIN_HEIGHT
            )
            if (w <= 0 || h <= 0) return s.fontSize
            val scale = context.resources.configuration.fontScale
            val dateHeight = if (s.showDate) 14f * scale else 0f
            val byHeight = (h - 12f - dateHeight) / (1.2f * scale)
            val byWidth = (w - 24f) / ((if (s.use24) 2.7f else 3.9f) * scale)
            return minOf(s.fontSize, byHeight, byWidth).coerceAtLeast(14f)
        }
    }
}
