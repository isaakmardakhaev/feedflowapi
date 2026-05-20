package org.latesoft.feedflow.service

import jakarta.transaction.Transactional
import org.latesoft.feedflow.model.Role
import org.latesoft.feedflow.model.User
import org.latesoft.feedflow.model.request.SignInRequest
import org.latesoft.feedflow.model.request.SignUpRequest
import org.latesoft.feedflow.model.response.JwtAuthenticationResponse
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service

@Service
class AuthService(
	private val userService: UserService,
	private val jwtService: JwtService,
	private val passwordEncoder: PasswordEncoder,
	private val authenticationManager: AuthenticationManager,
) {
	@Transactional
	fun signUp(request: SignUpRequest): JwtAuthenticationResponse {
		val user = User(
			username = request.name,
			password = passwordEncoder.encode(request.password)
				?: throw IllegalArgumentException("No password provided"),
			role = Role.ROLE_USER,
		)
		userService.create(user)
		return buildJwtResponse(user.username)
	}

	fun signIn(request: SignInRequest): JwtAuthenticationResponse {
		authenticationManager.authenticate(
			UsernamePasswordAuthenticationToken(
				request.name, request.password
			)
		)
		val user = userService.getByUsername(request.name)
		return buildJwtResponse(user.username)
	}

	private fun buildJwtResponse(username: String): JwtAuthenticationResponse {
		val tokens = jwtService.getNewTokens(username)
		return JwtAuthenticationResponse(
			accessToken = tokens.accessToken,
			refreshToken = tokens.refreshToken,
		)
	}
}