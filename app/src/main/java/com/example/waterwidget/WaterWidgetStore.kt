package com.example.waterwidget

import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object WaterWidgetKeys {
    val COUNT = intPreferencesKey("count")
    val LAST_DATE = stringPreferencesKey("last_date")
}

fun todayDateString(): String {
    val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    return formatter.format(Date())
}
