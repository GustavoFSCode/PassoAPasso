package com.gustavofscode.passoapasso

class PomodoroTime(elapsedMs: Long) {
    private val focusMs = FocusSession.DEFAULT_FOCUS_MINUTES * 60_000L
    private val cycleMs = focusMs + 5 * 60_000L
    private val position = elapsedMs % cycleMs
    val inFocus = position < focusMs
    private val duration = if (inFocus) focusMs else cycleMs - focusMs
    private val remaining = (if (inFocus) focusMs else cycleMs) - position

    val secondsLeft = (remaining + 999) / 1000
    val progress = (remaining * 100 / duration).toInt()
    val focusMinutes = ((elapsedMs / cycleMs * focusMs + minOf(position, focusMs)) / 60_000).toInt()
}
