package org.latesoft.feedflow.exception

import org.springframework.http.HttpStatus

class ResourceNotFoundException(
	message: String,
	val statusCode: HttpStatus = HttpStatus.NOT_FOUND,
) : RuntimeException(message)