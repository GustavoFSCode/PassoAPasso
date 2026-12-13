package com.gustavofscode.passoapasso

import org.junit.Assert.*
import org.junit.Test

class PomodoroTimeTest {
    @Test fun focusEndsAfterTwentyFiveMinutes() {
        assertEquals(1L, PomodoroTime(1_499_999).secondsLeft)
        val rest = PomodoroTime(1_500_000)
        assertFalse(rest.inFocus)
        assertEquals(300L, rest.secondsLeft)
        assertEquals(100, rest.progress)
    }

    @Test fun nextCycleExcludesBreakTime() {
        val timer = PomodoroTime(31 * 60_000L)
        assertTrue(timer.inFocus)
        assertEquals(26, timer.focusMinutes)
        assertEquals(1440L, timer.secondsLeft)
    }
}
