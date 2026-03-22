package com.flext.core.model

import java.time.Instant

data class PipelineOutput(
    val requestId: String,
    val pipelineType: PipelineType,
    val segments: List<SubtitleSegment>,
    val summaryForNextChunk: String?,
    val createdAt: Instant,
)
