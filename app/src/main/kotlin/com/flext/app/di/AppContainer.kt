package com.flext.app.di

import com.flext.data.di.TranslationGraph
import com.flext.domain.orchestration.PipelineManager

class AppContainer private constructor(
    val pipelineManager: PipelineManager,
) {
    companion object {
        fun create(): AppContainer {
            val graph = TranslationGraph()
            return AppContainer(pipelineManager = graph.pipelineManager)
        }
    }
}
