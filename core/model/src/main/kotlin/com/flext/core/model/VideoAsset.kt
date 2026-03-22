package com.flext.core.model

import java.time.Duration

data class VideoAsset(
    val sourceUrl: String,
    val mediaId: String,
    val duration: Duration? = null,
    val preferredSourceLanguage: String? = null,
    val targetLanguage: String,
)
