package org.latesoft.feedflow.model.response

data class ErrorResponse(
    val msg: String,
    val details: List<String> = emptyList()
)