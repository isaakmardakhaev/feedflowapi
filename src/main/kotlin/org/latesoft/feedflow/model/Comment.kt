package org.latesoft.feedflow.model

import com.fasterxml.jackson.annotation.JsonBackReference
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EntityListeners
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedDate
import org.springframework.data.jpa.domain.support.AuditingEntityListener
import java.time.LocalDateTime

@Entity
@EntityListeners(AuditingEntityListener::class)
class Comment(
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	val id: Long? = null,
	@Column(name = "body")
	var body: String,
	@ManyToOne
	@JoinColumn(name = "user_id")
	@JsonBackReference(value = "user-comments")
	var user: User? = null,
	@ManyToOne
	@JoinColumn(name = "post_id")
	@JsonBackReference(value = "comments-post")
	var post: Post? = null,
	@CreatedDate
	@Column(name = "created_at", nullable = false, updatable = false)
	var createdAt: LocalDateTime? = null,
	@LastModifiedDate
	@Column(name = "updated_at", nullable = false)
	var updatedAt: LocalDateTime? = null,
)