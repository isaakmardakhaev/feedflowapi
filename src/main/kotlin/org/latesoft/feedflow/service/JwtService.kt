package org.latesoft.feedflow.service

import io.jsonwebtoken.Jwts
import io.jsonwebtoken.io.Decoders
import io.jsonwebtoken.security.Keys
import org.apache.logging.log4j.LogManager
import org.latesoft.feedflow.model.JwtData
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import java.time.LocalDateTime
import java.time.ZoneId
import java.util.Date
import javax.crypto.SecretKey

@Service
class JwtService(@Value("\${jwt.secret}") private val secret: String) {
	private val logger = LogManager.getLogger(JwtService::class)
	private val signingKey: SecretKey by lazy {
		Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret))
	}

	fun getNewTokens(username: String): JwtData =
		JwtData(
			accessToken = generateAccessToken(username),
			refreshToken = generateRefreshToken(username),
		)

	fun getUsernameFromToken(token: String): String? =
		runCatching {
			Jwts.parser()
				.verifyWith(signingKey)
				.build()
				.parseSignedClaims(token)
				.payload
				.subject
		}.getOrNull()

	fun validateToken(token: String): Boolean =
		runCatching {
			Jwts.parser()
				.verifyWith(signingKey)
				.build()
				.parseSignedClaims(token)
				.payload
		}.onFailure { e ->
			logger.error("${e.javaClass.simpleName}", e)
		}.isSuccess

	private fun generateAccessToken(username: String): String =
		generateToken(
			username = username,
			date = Date.from(
				LocalDateTime.now()
					.plusMinutes(120)
					.atZone(ZoneId.systemDefault())
					.toInstant()
			),
		)

	private fun generateRefreshToken(username: String): String =
		generateToken(
			username = username,
			date = Date.from(
				LocalDateTime.now()
					.plusDays(92)
					.atZone(ZoneId.systemDefault())
					.toInstant()
			),
		)

	private fun generateToken(username: String, date: Date): String =
		Jwts.builder()
			.subject(username)
			.expiration(date)
			.signWith(signingKey)
			.compact()
}