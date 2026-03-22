package com.flext.data.context

import com.flext.domain.context.ContextManager
import java.util.concurrent.ConcurrentHashMap
import javax.inject.Inject

class InMemoryContextManager @Inject constructor() : ContextManager {
    private val summaries = ConcurrentHashMap<String, MutableMap<String, String>>()

    override suspend fun loadSummary(requestId: String, chunkId: String): String? =
        summaries[requestId]?.get(chunkId)

    override suspend fun saveSummary(requestId: String, chunkId: String, summary: String) {
        val requestSummaries = summaries.getOrPut(requestId) { ConcurrentHashMap() }
        requestSummaries[chunkId] = summary
    }

    override suspend fun clear(requestId: String) {
        summaries.remove(requestId)
    }
}
