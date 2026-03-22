package com.flext.data.pipeline.accurate

import com.flext.core.common.FlextResult
import com.flext.core.model.AudioChunk
import com.flext.core.model.PipelineJob
import com.flext.core.model.PipelineOutput
import com.flext.core.model.PipelineType
import com.flext.core.model.TranscriptToken
import com.flext.domain.context.ContextManager
import com.flext.domain.pipeline.accurate.AccuratePipeline
import com.flext.domain.timestamp.TimestampAligner
import java.time.Instant
import javax.inject.Inject

class DefaultAccuratePipeline @Inject constructor(
    private val config: AccuratePipelineConfig,
    private val geminiTranslationGateway: GeminiTranslationGateway,
    private val timestampAligner: TimestampAligner,
    private val contextManager: ContextManager,
) : AccuratePipeline {
    override suspend fun execute(job: PipelineJob): FlextResult<PipelineOutput> {
        val chunk = AudioChunk(
            chunkId = "accurate-0",
            source = job.preparedVideo,
            offset = java.time.Duration.ZERO,
            duration = config.maxAudioWindow,
            contextSummary = contextManager.loadSummary(job.requestId, "fast-0"),
        )
        val translatedLines = geminiTranslationGateway.translate(chunk, chunk.contextSummary)
        val output = PipelineOutput(
            requestId = job.requestId,
            pipelineType = PipelineType.ACCURATE,
            segments = timestampAligner.align(stubTranscript(chunk), translatedLines),
            summaryForNextChunk = "Accurate summary with expanded context.",
            createdAt = Instant.now(),
        )
        output.summaryForNextChunk?.let { contextManager.saveSummary(job.requestId, chunk.chunkId, it) }
        return FlextResult.Success(output)
    }

    private fun stubTranscript(chunk: AudioChunk): List<TranscriptToken> = listOf(
        TranscriptToken(
            text = "High fidelity segment from ${chunk.source.asset.sourceUrl}",
            startTime = java.time.Duration.ZERO,
            endTime = chunk.duration,
            confidence = 0.95f,
        ),
    )
}
