package com.flext.data.pipeline.fast

import com.flext.core.model.AudioChunk
import com.flext.core.model.TranscriptToken

interface LightweightTranslationGateway {
    suspend fun translate(
        chunk: AudioChunk,
        transcriptTokens: List<TranscriptToken>,
        targetLanguage: String,
    ): List<String>
}
