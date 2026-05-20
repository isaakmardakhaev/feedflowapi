package org.latesoft.feedflow.model.request

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "Comment request")
data class CommentRequest(
	@Schema(description = "Body")
	val body: String,
)