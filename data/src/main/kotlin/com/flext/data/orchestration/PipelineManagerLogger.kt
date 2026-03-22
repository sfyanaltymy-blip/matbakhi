package com.flext.data.orchestration

interface PipelineManagerLogger {
    fun log(step: String, message: String)
}

class ConsolePipelineManagerLogger : PipelineManagerLogger {
    override fun log(step: String, message: String) {
        println("[PipelineManager][$step] $message")
    }
}
