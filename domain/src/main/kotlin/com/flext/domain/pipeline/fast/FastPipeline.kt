package com.flext.domain.pipeline.fast

import com.flext.core.common.FlextResult
import com.flext.core.model.PipelineJob
import com.flext.core.model.PipelineOutput

interface FastPipeline {
    suspend fun execute(job: PipelineJob): FlextResult<PipelineOutput>
}
