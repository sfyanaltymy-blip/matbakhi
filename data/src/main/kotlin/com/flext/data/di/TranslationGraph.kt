package com.flext.data.di

import com.flext.data.context.InMemoryContextManager
import com.flext.data.orchestration.DefaultPipelineManager
import com.flext.data.pipeline.fast.DefaultFastPipeline
import com.flext.data.pipeline.fast.DefaultLightweightTranslationGateway
import com.flext.data.pipeline.fast.FastPipelineConfig
import com.flext.data.pipeline.fast.LightweightTranslationGateway
import com.flext.data.pipeline.fast.MockFastSpeechRecognizer
import com.flext.data.storage.InMemoryStorageSystem
import com.flext.data.timestamp.DefaultTimestampAligner
import com.flext.data.videoinput.DefaultVideoInputModule
import com.flext.domain.orchestration.PipelineManager

class TranslationGraph(
    lightweightGateway: LightweightTranslationGateway = DefaultLightweightTranslationGateway(),
) {
    private val contextManager = InMemoryContextManager()
    private val timestampAligner = DefaultTimestampAligner()
    private val storageSystem = InMemoryStorageSystem()
    private val videoInputModule = DefaultVideoInputModule()
    private val fastPipeline = DefaultFastPipeline(
        config = FastPipelineConfig(),
        speechRecognizer = MockFastSpeechRecognizer(),
        lightweightGateway = lightweightGateway,
        timestampAligner = timestampAligner,
        contextManager = contextManager,
    )

    val pipelineManager: PipelineManager = DefaultPipelineManager(
        videoInputModule = videoInputModule,
        fastPipeline = fastPipeline,
        storageSystem = storageSystem,
    )
}
