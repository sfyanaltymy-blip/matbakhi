package com.flext.domain.timestamp

import com.flext.core.model.SubtitleSegment
import com.flext.core.model.TranscriptToken

interface TimestampAligner {
    suspend fun align(
        transcriptTokens: List<TranscriptToken>,
        translatedText: List<String>,
    ): List<SubtitleSegment>
}
