package com.flext.data.pipeline.fast

import com.flext.core.model.AudioChunk
import com.flext.core.model.TranscriptToken
import javax.inject.Inject
import kotlinx.coroutines.delay

class DefaultLightweightTranslationGateway @Inject constructor(
    private val logger: FastPipelineLogger = ConsoleFastPipelineLogger(),
) : LightweightTranslationGateway {
    override suspend fun translate(
        chunk: AudioChunk,
        transcriptTokens: List<TranscriptToken>,
        targetLanguage: String,
    ): List<String> {
        logger.log(
            step = "translation_start",
            message = "Translating ${transcriptTokens.size} transcript tokens for chunk=${chunk.chunkId} to $targetLanguage",
        )
        delay(25)

        return transcriptTokens.mapIndexed { index, token ->
            "[$targetLanguage][flash-lite:${index + 1}] ${token.text}"
        }.also { lines ->
            logger.log(
                step = "translation_complete",
                message = "Produced ${lines.size} translated lines for chunk=${chunk.chunkId}",
            )
        }
    }
}
