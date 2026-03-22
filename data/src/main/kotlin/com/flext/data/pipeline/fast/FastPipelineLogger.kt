package com.flext.data.pipeline.fast

interface FastPipelineLogger {
    fun log(step: String, message: String)
}

class ConsoleFastPipelineLogger : FastPipelineLogger {
    override fun log(step: String, message: String) {
        println("[FastPipeline][$step] $message")
    }
}
