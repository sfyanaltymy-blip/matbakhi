package com.flext.core.model

import java.time.Instant

data class PreparedVideo(
    val asset: VideoAsset,
    val audioTrackUri: String,
    val preparedAt: Instant,
)
