package com.flext.core.common

sealed interface FlextResult<out T> {
    data class Success<T>(val value: T) : FlextResult<T>
    data class Failure(val error: FlextError) : FlextResult<Nothing>
}

data class FlextError(
    val code: String,
    val message: String,
    val recoverable: Boolean,
)
