package org.latesoft.feedflow.repository

import org.latesoft.feedflow.model.Comment
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface CommentRepository : JpaRepository<Comment, Long> {
	fun findAllByPostId(postId: Long): List<Comment>
}