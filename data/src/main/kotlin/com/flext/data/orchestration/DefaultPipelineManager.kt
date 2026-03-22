package com.flext.data.orchestration

import com.flext.core.common.AppDispatchers
import com.flext.core.common.FlextError
import com.flext.core.common.FlextResult
import com.flext.core.model.PipelineJob
import com.flext.core.model.StorageTier
import com.flext.core.model.VideoAsset
import com.flext.domain.orchestration.PipelineManager
import com.flext.domain.orchestration.PipelineUpdate
import com.flext.domain.pipeline.fast.FastPipeline
import com.flext.domain.storage.StorageSystem
import com.flext.domain.videoinput.VideoInputModule
import java.time.Instant
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class DefaultPipelineManager @Inject constructor(
    private val videoInputModule: VideoInputModule,
    private val fastPipeline: FastPipeline,
    private val storageSystem: StorageSystem,
    private val logger: PipelineManagerLogger = ConsolePipelineManagerLogger(),
    private val dispatchers: AppDispatchers = AppDispatchers(),
) : PipelineManager {
    override fun run(videoAsset: VideoAsset): Flow<PipelineUpdate> = flow {
        logger.log(
            step = "video_preparation_start",
            message = "Preparing video for mediaId=${videoAsset.mediaId} targetLanguage=${videoAsset.targetLanguage}",
        )
        emit(
            PipelineUpdate.Loading(
                requestId = videoAsset.mediaId,
                message = "Preparing video input",
            ),
        )

        val preparedVideo = when (val preparedResult = videoInputModule.prepare(videoAsset)) {
            is FlextResult.Success -> preparedResult.value
            is FlextResult.Failure -> throw IllegalStateException(preparedResult.error.message)
        }
        logger.log(
            step = "video_preparation_complete",
            message = "Prepared video for mediaId=${videoAsset.mediaId} audioUri=${preparedVideo.audioTrackUri}",
        )

        val job = PipelineJob(
            requestId = videoAsset.mediaId,
            preparedVideo = preparedVideo,
            createdAt = Instant.now(),
        )
        logger.log(
            step = "fast_pipeline_start",
            message = "Starting fast pipeline for request=${job.requestId}",
        )
        emit(
            PipelineUpdate.Loading(
                requestId = job.requestId,
                message = "Running fast pipeline",
            ),
        )

        val fastOutput = when (val fastResult = fastPipeline.execute(job)) {
            is FlextResult.Success -> fastResult.value
            is FlextResult.Failure -> throw IllegalStateException(fastResult.error.message)
        }

        when (val storageResult = storageSystem.write(fastOutput, StorageTier.FAST)) {
            is FlextResult.Success -> {
                logger.log(
                    step = "fast_result_ready",
                    message = "Saved fast result for request=${job.requestId} segments=${fastOutput.segments.size}",
                )
                emit(PipelineUpdate.FastResultReady(fastOutput))
            }
            is FlextResult.Failure -> throw IllegalStateException(storageResult.error.message)
        }
    }.flowOn(dispatchers.io)

    override suspend fun cancel(requestId: String): FlextResult<Unit> {
        return FlextResult.Failure(
            FlextError(
                code = "not_implemented",
                message = "Cancellation tracking for $requestId will be added with WorkManager integration.",
                recoverable = true,
            ),
        )
    }
}
