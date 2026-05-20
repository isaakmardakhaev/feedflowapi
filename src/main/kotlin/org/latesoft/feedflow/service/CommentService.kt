package org.latesoft.feedflow.service

import org.latesoft.feedflow.exception.AccessDeniedException
import org.latesoft.feedflow.exception.ResourceNotFoundException
import org.latesoft.feedflow.model.Comment
import org.latesoft.feedflow.model.User
import org.latesoft.feedflow.repository.CommentRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class CommentService(
	private val commentRepository: CommentRepository,
	private val postService: PostService,
	private val userService: UserService
) {
	fun getAllByPostId(postId: Long): List<Comment> =
		commentRepository.findAllByPostId(postId)

	fun getCommentById(commentId: Long): Comment? =
		commentRepository.findByIdOrNull(commentId)

	@Transactional
	fun createComment(body: String, postId: Long): Comment {
		val currentUser = userService.getCurrentUser()
		val post = postService.getPostById(postId)
		val comment = Comment(
			body = body,
			post = post,
			user = currentUser
		)
		return commentRepository.save(comment)
	}

	@Transactional
	fun updateComment(id: Long, body: String): Comment {
		val currentUser = userService.getCurrentUser()
		val comment = getCommentByIdAndUser(id, currentUser)
		comment.body = body
		return commentRepository.save(comment)
	}

	@Transactional
	fun deleteComment(id: Long) {
		val currentUser = userService.getCurrentUser()
		val comment = getCommentByIdAndUser(id, currentUser)
		commentRepository.delete(comment)
	}

	private fun getCommentByIdAndUser(commentId: Long, user: User): Comment {
		val comment = getCommentById(commentId)
			?: throw ResourceNotFoundException("Comment $commentId not found")

		if (comment.user?.id != user.id)
			throw AccessDeniedException("Access for comment $commentId denied")

		return comment
	}
}