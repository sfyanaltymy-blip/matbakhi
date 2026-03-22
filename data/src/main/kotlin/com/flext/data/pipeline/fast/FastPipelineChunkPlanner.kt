package com.flext.data.pipeline.fast

import com.flext.core.model.AudioChunk
import com.flext.core.model.PreparedVideo
import java.time.Duration

class FastPipelineChunkPlanner {
    fun planInitialChunks(preparedVideo: PreparedVideo, config: FastPipelineConfig): List<AudioChunk> {
        val actualDuration = preparedVideo.asset.duration ?: config.maxAudioWindow
        val firstWindowDuration = minOf(actualDuration, config.maxAudioWindow)

        return listOf(
            AudioChunk(
                chunkId = "fast-0",
                source = preparedVideo,
                offset = Duration.ZERO,
                duration = firstWindowDuration,
                contextSummary = null,
            ),
        )
    }
}
