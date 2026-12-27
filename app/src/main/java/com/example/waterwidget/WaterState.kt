package com.example.waterwidget

data class WaterState(
    val count: Int = 0,
    val lastDate: String = ""
)

/**
 * Returns the state normalized for [today]:
 * - If [state.lastDate] differs from [today], resets count to 0.
 * - Normalizes any negative count to 0.
 */
fun resolveForDate(state: WaterState, today: String): WaterState {
    return if (state.lastDate == today) {
        state.copy(count = state.count.coerceAtLeast(0))
    } else {
        WaterState(count = 0, lastDate = today)
    }
}

fun increment(state: WaterState, today: String): WaterState {
    val current = resolveForDate(state, today)
    return current.copy(count = current.count + 1)
}

fun decrement(state: WaterState, today: String): WaterState {
    val current = resolveForDate(state, today)
    return current.copy(count = (current.count - 1).coerceAtLeast(0))
}
