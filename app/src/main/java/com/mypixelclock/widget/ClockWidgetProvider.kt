package com.mypixelclock.widget

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews
import com.mypixelclock.R
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ClockWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        ids.forEach { id ->
            val views = RemoteViews(context.packageName, R.layout.widget_clock)
            val date = SimpleDateFormat("EEEE, MMMM d", Locale.getDefault())
                .format(Date()).uppercase(Locale.getDefault())
            views.setTextViewText(R.id.widget_date, date)
            manager.updateAppWidget(id, views)
        }
    }
}
