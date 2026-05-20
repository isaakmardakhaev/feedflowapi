package org.latesoft.feedflow.repository

import org.latesoft.feedflow.model.Post
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface PostRepository : JpaRepository<Post, Long> {
	fun findPostsByUserId(userId: Long): List<Post>
}