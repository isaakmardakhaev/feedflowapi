package org.latesoft.feedflow.service

import org.latesoft.feedflow.exception.AccessDeniedException
import org.latesoft.feedflow.exception.ResourceNotFoundException
import org.latesoft.feedflow.model.Post
import org.latesoft.feedflow.model.User
import org.latesoft.feedflow.repository.PostRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class PostService(
	private val postRepository: PostRepository,
	private val userService: UserService,
) {
	fun getAllByUserId(userId: Long): List<Post> =
		postRepository.findPostsByUserId(userId)

	fun getPostById(id: Long): Post? =
		postRepository.findByIdOrNull(id)

	@Transactional
	fun createPost(title: String, body: String): Post {
		val currentUser = userService.getCurrentUser()
		val post = Post(
			title = title,
			body = body,
			user = currentUser,
		)
		return postRepository.save(post)
	}

	@Transactional
	fun updatePost(id: Long, title: String, body: String): Post {
		val currentUser = userService.getCurrentUser()
		val post = getPostByIdAndUser(id, currentUser)
		post.title = title
		post.body = body
		return postRepository.save(post)
	}

	@Transactional
	fun deletePost(id: Long) {
		val currentUser = userService.getCurrentUser()
		val post = getPostByIdAndUser(id, currentUser)
		postRepository.delete(post)
	}

	private fun getPostByIdAndUser(id: Long, user: User): Post {
		val post = getPostById(id)
			?: throw ResourceNotFoundException("Post with id $id not found")

		if (post.user?.id != user.id)
			throw AccessDeniedException("Access to post with id $id denied")

		return post
	}
}