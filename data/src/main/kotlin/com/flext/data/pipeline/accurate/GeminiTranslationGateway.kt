package com.flext.data.pipeline.accurate

import com.flext.core.model.AudioChunk

interface GeminiTranslationGateway {
    suspend fun translate(chunk: AudioChunk, priorContextSummary: String?): List<String>
}
