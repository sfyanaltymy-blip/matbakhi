package com.flext.core.model

import java.time.Duration

data class SubtitleSegment(
    val segmentId: String,
    val startTime: Duration,
    val endTime: Duration,
    val sourceText: String,
    val translatedText: String,
)
