package org.latesoft.feedflow.exception

import org.springframework.http.HttpStatus

class AccessDeniedException(
	message: String,
	val statusCode: HttpStatus = HttpStatus.FORBIDDEN,
) : RuntimeException(message)