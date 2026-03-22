package com.flext.app

import com.flext.app.di.AppContainer
import com.flext.core.model.VideoAsset
import com.flext.domain.orchestration.PipelineUpdate
import java.time.Duration
import java.util.UUID
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.runBlocking

class TestRunner {
    suspend fun run(container: AppContainer) {
        val videoUrl = DEFAULT_VIDEO_URL
        val targetLanguage = DEFAULT_TARGET_LANGUAGE
        val updates = executeFast(
            pipelineManager = container.pipelineManager,
            videoUrl = videoUrl,
            language = targetLanguage,
        )

        println("[TestRunner] Starting FAST pipeline for url=$videoUrl targetLanguage=$targetLanguage")
        updates.collect { update ->
            when (update) {
                is PipelineUpdate.Loading -> println(
                    "[TestRunner] Loading request=${update.requestId} message=${update.message}",
                )
                is PipelineUpdate.FastResultReady -> println(
                    "[TestRunner] FastResultReady request=${update.value.requestId} segments=${update.value.segments}",
                )
                is PipelineUpdate.Progress -> println(
                    "[TestRunner] Progress request=${update.value.requestId} message=${update.value.statusMessage}",
                )
                is PipelineUpdate.AccurateResultReady -> println(
                    "[TestRunner] AccurateResultReady request=${update.value.requestId}",
                )
            }
        }
    }

    fun runBlocking(container: AppContainer) {
        runBlocking { run(container) }
    }

    private fun executeFast(
        pipelineManager: com.flext.domain.orchestration.PipelineManager,
        videoUrl: String,
        language: String,
    ): Flow<PipelineUpdate> {
        val asset = VideoAsset(
            sourceUrl = videoUrl,
            mediaId = UUID.randomUUID().toString(),
            duration = Duration.ofMinutes(5),
            preferredSourceLanguage = "en",
            targetLanguage = language,
        )
        return pipelineManager.run(asset)
    }

    private companion object {
        const val DEFAULT_VIDEO_URL = "https://example.com/flext-demo.mp4"
        const val DEFAULT_TARGET_LANGUAGE = "es"
    }
}
