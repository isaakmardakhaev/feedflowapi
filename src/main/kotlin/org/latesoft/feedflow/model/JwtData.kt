package org.latesoft.feedflow.model

data class JwtData(
	val accessToken: String,
	val refreshToken: String
)