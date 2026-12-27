package com.example.waterwidget

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.glance.state.PreferencesGlanceStateDefinition

private suspend fun applyWaterDelta(
    context: Context,
    glanceId: GlanceId,
    transform: (WaterState, String) -> WaterState
) {
    val today = todayDateString()
    updateAppWidgetState(
        context = context,
        definition = PreferencesGlanceStateDefinition,
        glanceId = glanceId
    ) { prefs ->
        val current = WaterState(
            count = prefs[WaterWidgetKeys.COUNT] ?: 0,
            lastDate = prefs[WaterWidgetKeys.LAST_DATE] ?: ""
        )
        val updated = transform(current, today)
        prefs.toMutablePreferences().apply {
            this[WaterWidgetKeys.COUNT] = updated.count
            this[WaterWidgetKeys.LAST_DATE] = updated.lastDate
        }
    }
    WaterWidget().update(context, glanceId)
}

class IncrementWaterAction : ActionCallback {
    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        parameters: ActionParameters
    ) {
        applyWaterDelta(context, glanceId, ::increment)
    }
}

class DecrementWaterAction : ActionCallback {
    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        parameters: ActionParameters
    ) {
        applyWaterDelta(context, glanceId, ::decrement)
    }
}
