package com.flext.data.storage

import com.flext.core.common.FlextResult
import com.flext.core.model.PipelineOutput
import com.flext.core.model.StorageTier
import com.flext.domain.storage.StorageSystem
import java.util.concurrent.ConcurrentHashMap
import javax.inject.Inject

class InMemoryStorageSystem @Inject constructor() : StorageSystem {
    private val storage = ConcurrentHashMap<StorageTier, MutableMap<String, PipelineOutput>>()

    override suspend fun write(output: PipelineOutput, tier: StorageTier): FlextResult<Unit> {
        val tierBucket = storage.getOrPut(tier) { ConcurrentHashMap() }
        tierBucket[output.requestId] = output
        return FlextResult.Success(Unit)
    }

    override suspend fun latest(requestId: String, tier: StorageTier): FlextResult<PipelineOutput?> {
        val output = storage[tier]?.get(requestId)
        return FlextResult.Success(output)
    }
}
