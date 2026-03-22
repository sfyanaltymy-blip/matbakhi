package com.flext.domain.context

interface ContextManager {
    suspend fun loadSummary(requestId: String, chunkId: String): String?
    suspend fun saveSummary(requestId: String, chunkId: String, summary: String)
    suspend fun clear(requestId: String)
}
