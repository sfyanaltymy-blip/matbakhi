package com.flext.core.model

data class PipelineProgress(
    val requestId: String,
    val pipelineType: PipelineType,
    val completedChunks: Int,
    val totalChunks: Int,
    val statusMessage: String,
)
