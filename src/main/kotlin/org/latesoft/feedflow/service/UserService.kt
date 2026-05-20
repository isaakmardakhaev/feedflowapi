package org.latesoft.feedflow.service

import org.latesoft.feedflow.exception.UnauthorizedException
import org.latesoft.feedflow.exception.UserAlreadyExistsException
import org.latesoft.feedflow.model.User
import org.latesoft.feedflow.model.UserDetailsImpl
import org.latesoft.feedflow.repository.UserRepository
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class UserService(private val userRepository: UserRepository) : UserDetailsService {
	override fun loadUserByUsername(username: String): UserDetails =
		UserDetailsImpl(getByUsername(username))

	@Transactional
	fun create(user: User): User {
		assertUsernameAvailable(user.username)
		return userRepository.save(user)
	}

	fun getByUsername(username: String): User =
		userRepository.findByUsername(username)
			?: throw UsernameNotFoundException("User $username not found")

	fun getCurrentUser(): User {
		val username = SecurityContextHolder.getContext().authentication?.name
			?: throw UnauthorizedException("Unauthorized user")
		return userRepository.findByUsername(username)
			?: throw UnauthorizedException("User $username no longer exists")
	}

	private fun assertUsernameAvailable(username: String) {
		if (userRepository.existsByUsername(username))
			throw UserAlreadyExistsException("User $username already exists")
	}
}