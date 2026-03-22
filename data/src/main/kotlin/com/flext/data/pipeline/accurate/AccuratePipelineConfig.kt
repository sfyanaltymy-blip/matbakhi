package com.flext.data.pipeline.accurate

import java.time.Duration

data class AccuratePipelineConfig(
    val maxAudioWindow: Duration = Duration.ofMinutes(40),
    val chunkSize: Duration = Duration.ofMinutes(4),
)
