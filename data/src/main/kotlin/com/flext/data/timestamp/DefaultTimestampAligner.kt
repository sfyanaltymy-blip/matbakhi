package com.flext.data.timestamp

import com.flext.core.model.SubtitleSegment
import com.flext.core.model.TranscriptToken
import com.flext.domain.timestamp.TimestampAligner
import javax.inject.Inject

class DefaultTimestampAligner @Inject constructor() : TimestampAligner {
    override suspend fun align(
        transcriptTokens: List<TranscriptToken>,
        translatedText: List<String>,
    ): List<SubtitleSegment> {
        return translatedText.mapIndexed { index, text ->
            val token = transcriptTokens.getOrElse(index) { transcriptTokens.lastOrNull() ?: emptyToken() }
            SubtitleSegment(
                segmentId = "segment-$index",
                startTime = token.startTime,
                endTime = token.endTime,
                sourceText = token.text,
                translatedText = text,
            )
        }
    }

    private fun emptyToken() = TranscriptToken(
        text = "",
        startTime = java.time.Duration.ZERO,
        endTime = java.time.Duration.ZERO,
        confidence = 0f,
    )
}
