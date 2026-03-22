package com.flext.core.model

import java.time.Duration

data class AudioChunk(
    val chunkId: String,
    val source: PreparedVideo,
    val offset: Duration,
    val duration: Duration,
    val contextSummary: String? = null,
)
