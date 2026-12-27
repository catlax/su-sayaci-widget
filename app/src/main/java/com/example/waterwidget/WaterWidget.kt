package com.example.waterwidget

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.datastore.preferences.core.Preferences
import androidx.glance.Button
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.LocalSize
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.SizeMode
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.currentState
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.width
import androidx.glance.state.PreferencesGlanceStateDefinition
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle

class WaterWidget : GlanceAppWidget() {

    override val stateDefinition = PreferencesGlanceStateDefinition

    override val sizeMode = SizeMode.Responsive(
        setOf(COMPACT_SIZE, STANDARD_SIZE)
    )

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            val prefs = currentState<Preferences>()
            val rawState = WaterState(
                count = prefs[WaterWidgetKeys.COUNT] ?: 0,
                lastDate = prefs[WaterWidgetKeys.LAST_DATE] ?: ""
            )
            val state = resolveForDate(rawState, todayDateString())

            GlanceTheme {
                val size = LocalSize.current
                if (size.width >= STANDARD_SIZE.width) {
                    StandardWaterContent(count = state.count)
                } else {
                    CompactWaterContent(count = state.count)
                }
            }
        }
    }

    companion object {
        private val COMPACT_SIZE = DpSize(120.dp, 120.dp)
        private val STANDARD_SIZE = DpSize(240.dp, 80.dp)
    }
}

@Composable
private fun StandardWaterContent(count: Int) {
    Row(
        modifier = GlanceModifier
            .fillMaxSize()
            .cornerRadius(24.dp)
            .background(GlanceTheme.colors.surface)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "💧",
            style = TextStyle(fontSize = 24.sp)
        )
        Spacer(modifier = GlanceModifier.width(12.dp))
        Column(modifier = GlanceModifier.defaultWeight()) {
            Text(
                text = count.toString(),
                style = TextStyle(
                    color = GlanceTheme.colors.onSurface,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold
                )
            )
            Text(
                text = "bardak su",
                style = TextStyle(
                    color = GlanceTheme.colors.onSurfaceVariant,
                    fontSize = 12.sp
                )
            )
        }
        Button(
            text = "−",
            onClick = actionRunCallback<DecrementWaterAction>()
        )
        Spacer(modifier = GlanceModifier.width(8.dp))
        Button(
            text = "+",
            onClick = actionRunCallback<IncrementWaterAction>()
        )
    }
}

@Composable
private fun CompactWaterContent(count: Int) {
    Column(
        modifier = GlanceModifier
            .fillMaxSize()
            .cornerRadius(24.dp)
            .background(GlanceTheme.colors.surface)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "💧 Bugün",
            style = TextStyle(
                color = GlanceTheme.colors.onSurfaceVariant,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
        )
        Spacer(modifier = GlanceModifier.height(4.dp))
        Text(
            text = count.toString(),
            style = TextStyle(
                color = GlanceTheme.colors.onSurface,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )
        )
        Spacer(modifier = GlanceModifier.height(8.dp))
        Row(
            modifier = GlanceModifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                text = "−",
                onClick = actionRunCallback<DecrementWaterAction>()
            )
            Spacer(modifier = GlanceModifier.width(8.dp))
            Button(
                text = "+",
                onClick = actionRunCallback<IncrementWaterAction>()
            )
        }
    }
}
