package com.flext.data.pipeline.fast

import com.flext.core.model.AudioChunk
import com.flext.core.model.TranscriptToken

interface FastSpeechRecognizer {
    suspend fun transcribe(chunk: AudioChunk): List<TranscriptToken>
}
