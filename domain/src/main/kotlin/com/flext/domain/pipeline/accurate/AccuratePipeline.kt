package com.flext.domain.pipeline.accurate

import com.flext.core.common.FlextResult
import com.flext.core.model.PipelineJob
import com.flext.core.model.PipelineOutput

interface AccuratePipeline {
    suspend fun execute(job: PipelineJob): FlextResult<PipelineOutput>
}
