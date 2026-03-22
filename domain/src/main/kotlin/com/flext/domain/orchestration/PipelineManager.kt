package com.flext.domain.orchestration

import com.flext.core.common.FlextResult
import com.flext.core.model.VideoAsset
import kotlinx.coroutines.flow.Flow

interface PipelineManager {
    fun run(videoAsset: VideoAsset): Flow<PipelineUpdate>
    suspend fun cancel(requestId: String): FlextResult<Unit>
}
