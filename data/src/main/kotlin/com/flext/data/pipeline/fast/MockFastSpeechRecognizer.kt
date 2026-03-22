package com.flext.data.pipeline.fast

import com.flext.core.model.AudioChunk
import com.flext.core.model.TranscriptToken
import kotlin.math.max
import javax.inject.Inject
import kotlinx.coroutines.delay

class MockFastSpeechRecognizer @Inject constructor(
    private val logger: FastPipelineLogger = ConsoleFastPipelineLogger(),
) : FastSpeechRecognizer {
    override suspend fun transcribe(chunk: AudioChunk): List<TranscriptToken> {
        logger.log(
            step = "stt_start",
            message = "Transcribing chunk=${chunk.chunkId} offset=${chunk.offset.seconds}s duration=${chunk.duration.seconds}s",
        )
        delay(40)

        val tokenCount = max(1, (chunk.duration.seconds / 30).toInt())
        val sliceDuration = chunk.duration.dividedBy(tokenCount.toLong())

        return List(tokenCount) { index ->
            val start = sliceDuration.multipliedBy(index.toLong())
            val end = if (index == tokenCount - 1) chunk.duration else sliceDuration.multipliedBy((index + 1).toLong())
            TranscriptToken(
                text = buildTranscriptText(chunk, index),
                startTime = start,
                endTime = end,
                confidence = 0.82f,
            )
        }.also { tokens ->
            logger.log(
                step = "stt_complete",
                message = "Generated ${tokens.size} transcript tokens for chunk=${chunk.chunkId}",
            )
        }
    }

    private fun buildTranscriptText(chunk: AudioChunk, index: Int): String {
        val sourceLanguage = chunk.source.asset.preferredSourceLanguage ?: "auto"
        return "Fast transcript ${index + 1} from ${chunk.source.asset.mediaId} in $sourceLanguage"
    }
}
