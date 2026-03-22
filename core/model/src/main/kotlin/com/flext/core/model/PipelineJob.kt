package com.flext.core.model

import java.time.Instant

data class PipelineJob(
    val requestId: String,
    val preparedVideo: PreparedVideo,
    val createdAt: Instant,
)
