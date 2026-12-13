package com.gustavofscode.passoapasso

import org.junit.Assert.*
import org.junit.Test

class PomodoroTimeTest {
    @Test fun firstSecondKeepsTheFullMinuteDisplayUntilItElapses() {
        assertEquals(1500L, PomodoroTime(999).secondsLeft)
        assertEquals(1499L, PomodoroTime(1000).secondsLeft)
    }

    @Test fun breakEndsExactlyAtThirtyMinutes() {
        val lastSecond = PomodoroTime(1_799_999)
        assertFalse(lastSecond.inFocus)
        assertEquals(1L, lastSecond.secondsLeft)
        val next = PomodoroTime(1_800_000)
        assertTrue(next.inFocus)
        assertEquals(1500L, next.secondsLeft)
        assertEquals(25, next.focusMinutes)
    }

    @Test fun summaryCountsOnlyWholeMinutesAcrossSeveralBreaks() {
        assertEquals(50, PomodoroTime(60 * 60_000L + 59_999).focusMinutes)
        assertEquals(51, PomodoroTime(61 * 60_000L).focusMinutes)
    }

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
