package com.flext.data.pipeline.fast

import java.time.Duration

data class FastPipelineConfig(
    val maxAudioWindow: Duration = Duration.ofMinutes(5),
    val chunkSize: Duration = Duration.ofSeconds(30),
)
