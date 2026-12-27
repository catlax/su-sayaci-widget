package com.example.waterwidget

import org.junit.Assert.assertEquals
import org.junit.Test

class WaterStateTest {

    @Test
    fun resolveForDate_keepsCountOnSameDay() {
        val state = WaterState(count = 5, lastDate = "2026-12-27")
        val result = resolveForDate(state, "2026-12-27")
        assertEquals(WaterState(count = 5, lastDate = "2026-12-27"), result)
    }

    @Test
    fun resolveForDate_resetsCountOnNewDay() {
        val state = WaterState(count = 6, lastDate = "2026-12-26")
        val result = resolveForDate(state, "2026-12-27")
        assertEquals(WaterState(count = 0, lastDate = "2026-12-27"), result)
    }

    @Test
    fun resolveForDate_normalizesNegativeCount() {
        val state = WaterState(count = -3, lastDate = "2026-12-27")
        val result = resolveForDate(state, "2026-12-27")
        assertEquals(WaterState(count = 0, lastDate = "2026-12-27"), result)
    }

    @Test
    fun increment_addsOneOnSameDay() {
        val state = WaterState(count = 3, lastDate = "2026-12-27")
        val result = increment(state, "2026-12-27")
        assertEquals(WaterState(count = 4, lastDate = "2026-12-27"), result)
    }

    @Test
    fun increment_resetsThenAddsOneOnNewDay() {
        val state = WaterState(count = 8, lastDate = "2026-12-26")
        val result = increment(state, "2026-12-27")
        assertEquals(WaterState(count = 1, lastDate = "2026-12-27"), result)
    }

    @Test
    fun increment_setsDateAndCountOnFreshInstall() {
        val state = WaterState(count = 0, lastDate = "")
        val result = increment(state, "2026-12-27")
        assertEquals(WaterState(count = 1, lastDate = "2026-12-27"), result)
    }

    @Test
    fun decrement_subtractsOneOnSameDay() {
        val state = WaterState(count = 3, lastDate = "2026-12-27")
        val result = decrement(state, "2026-12-27")
        assertEquals(WaterState(count = 2, lastDate = "2026-12-27"), result)
    }

    @Test
    fun decrement_staysZeroWhenAlreadyZero() {
        val state = WaterState(count = 0, lastDate = "2026-12-27")
        val result = decrement(state, "2026-12-27")
        assertEquals(WaterState(count = 0, lastDate = "2026-12-27"), result)
    }

    @Test
    fun decrement_resetsToZeroOnNewDay() {
        val state = WaterState(count = 5, lastDate = "2026-12-26")
        val result = decrement(state, "2026-12-27")
        assertEquals(WaterState(count = 0, lastDate = "2026-12-27"), result)
    }
}
