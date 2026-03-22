package com.flext.domain.videoinput

import com.flext.core.common.FlextResult
import com.flext.core.model.PreparedVideo
import com.flext.core.model.VideoAsset

interface VideoInputModule {
    suspend fun prepare(videoAsset: VideoAsset): FlextResult<PreparedVideo>
}
