package com.flext.core.model

import java.time.Duration

data class TranscriptToken(
    val text: String,
    val startTime: Duration,
    val endTime: Duration,
    val confidence: Float,
)
