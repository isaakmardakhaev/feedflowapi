package org.latesoft.feedflow.exception

import org.springframework.http.HttpStatus

class UnauthorizedException(
    message: String,
    val statusCode: HttpStatus = HttpStatus.UNAUTHORIZED
) : RuntimeException(message)