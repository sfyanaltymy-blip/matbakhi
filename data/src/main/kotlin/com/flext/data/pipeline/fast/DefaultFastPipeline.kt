package com.flext.data.pipeline.fast

import com.flext.core.common.AppDispatchers
import com.flext.core.common.FlextResult
import com.flext.core.model.PipelineJob
import com.flext.core.model.PipelineOutput
import com.flext.core.model.PipelineType
import com.flext.core.model.TranscriptToken
import com.flext.domain.context.ContextManager
import com.flext.domain.pipeline.fast.FastPipeline
import com.flext.domain.timestamp.TimestampAligner
import java.time.Instant
import javax.inject.Inject
import kotlinx.coroutines.withContext

class DefaultFastPipeline @Inject constructor(
    private val config: FastPipelineConfig,
    private val speechRecognizer: FastSpeechRecognizer,
    private val lightweightGateway: LightweightTranslationGateway,
    private val timestampAligner: TimestampAligner,
    private val contextManager: ContextManager,
    private val chunkPlanner: FastPipelineChunkPlanner = FastPipelineChunkPlanner(),
    private val logger: FastPipelineLogger = ConsoleFastPipelineLogger(),
    private val dispatchers: AppDispatchers = AppDispatchers(),
) : FastPipeline {
    override suspend fun execute(job: PipelineJob): FlextResult<PipelineOutput> = withContext(dispatchers.default) {
        logger.log(
            step = "pipeline_start",
            message = "Preparing fast pipeline for request=${job.requestId} source=${job.preparedVideo.asset.sourceUrl}",
        )

        val chunk = chunkPlanner.planInitialChunks(job.preparedVideo, config).first()
        logger.log(
            step = "chunk_selected",
            message = "Processing chunk=${chunk.chunkId} offset=${chunk.offset.seconds}s duration=${chunk.duration.seconds}s",
        )

        val transcriptTokens = speechRecognizer.transcribe(chunk)
        val translatedLines = lightweightGateway.translate(
            chunk = chunk,
            transcriptTokens = transcriptTokens,
            targetLanguage = job.preparedVideo.asset.targetLanguage,
        )
        val segments = timestampAligner.align(
            transcriptTokens = transcriptTokens,
            translatedText = translatedLines,
        )

        val summary = buildSummary(transcriptTokens)
        contextManager.saveSummary(job.requestId, chunk.chunkId, summary)
        logger.log(
            step = "summary_saved",
            message = "Stored fast context summary for request=${job.requestId} chunk=${chunk.chunkId}",
        )
        logger.log(
            step = "pipeline_complete",
            message = "Fast pipeline created ${segments.size} subtitle segments for request=${job.requestId}",
        )

        FlextResult.Success(
            PipelineOutput(
                requestId = job.requestId,
                pipelineType = PipelineType.FAST,
                segments = segments,
                summaryForNextChunk = summary,
                createdAt = Instant.now(),
            ),
        )
    }

    private fun buildSummary(transcriptTokens: List<TranscriptToken>): String {
        return transcriptTokens
            .take(3)
            .joinToString(separator = " | ") { token -> token.text }
            .ifBlank { "No transcript captured for the first fast chunk." }
    }
}
