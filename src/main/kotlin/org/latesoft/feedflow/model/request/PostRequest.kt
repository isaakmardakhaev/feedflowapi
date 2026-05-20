package org.latesoft.feedflow.model.request

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "Post request")
data class PostRequest(
	@Schema(description = "Title")
	val title: String,
	@Schema(description = "Body")
	val body: String,
)