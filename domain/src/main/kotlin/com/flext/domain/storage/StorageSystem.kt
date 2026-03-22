package com.flext.domain.storage

import com.flext.core.common.FlextResult
import com.flext.core.model.PipelineOutput
import com.flext.core.model.StorageTier

interface StorageSystem {
    suspend fun write(output: PipelineOutput, tier: StorageTier): FlextResult<Unit>
    suspend fun latest(requestId: String, tier: StorageTier): FlextResult<PipelineOutput?>
}
