package com.flext.domain.orchestration

import com.flext.core.model.PipelineOutput
import com.flext.core.model.PipelineProgress

sealed interface PipelineUpdate {
    data class Loading(
        val requestId: String,
        val message: String,
    ) : PipelineUpdate

    data class Progress(val value: PipelineProgress) : PipelineUpdate
    data class FastResultReady(val value: PipelineOutput) : PipelineUpdate
    data class AccurateResultReady(val value: PipelineOutput) : PipelineUpdate
}
