package com.flext.data.videoinput

import com.flext.core.common.FlextError
import com.flext.core.common.FlextResult
import com.flext.core.model.PreparedVideo
import com.flext.core.model.VideoAsset
import com.flext.domain.videoinput.VideoInputModule
import java.time.Instant
import javax.inject.Inject

class DefaultVideoInputModule @Inject constructor() : VideoInputModule {
    override suspend fun prepare(videoAsset: VideoAsset): FlextResult<PreparedVideo> {
        if (videoAsset.sourceUrl.isBlank()) {
            return FlextResult.Failure(
                FlextError(
                    code = "video_url_missing",
                    message = "Video URL is required before processing can begin.",
                    recoverable = true,
                ),
            )
        }

        return FlextResult.Success(
            PreparedVideo(
                asset = videoAsset,
                audioTrackUri = "prepared://${videoAsset.mediaId}",
                preparedAt = Instant.now(),
            ),
        )
    }
}
