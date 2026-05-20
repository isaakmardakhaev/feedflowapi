package org.latesoft.feedflow.model

import com.fasterxml.jackson.annotation.JsonBackReference
import com.fasterxml.jackson.annotation.JsonManagedReference
import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EntityListeners
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.OneToMany
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedDate
import org.springframework.data.jpa.domain.support.AuditingEntityListener
import java.time.LocalDateTime

@Entity
@EntityListeners(AuditingEntityListener::class)
class Post(
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	val id: Long? = null,
	@Column(name = "title", nullable = false)
	var title: String,
	@Column(name = "body", nullable = false)
	var body: String,
	@CreatedDate
	@Column(name = "created_at", nullable = false, updatable = false)
	var createdAt: LocalDateTime? = null,
	@LastModifiedDate
	@Column(name = "updated_at", nullable = false)
	var updatedAt: LocalDateTime? = null,
	@ManyToOne
	@JoinColumn(name = "user_id")
	@JsonBackReference(value = "user-posts")
	var user: User? = null,
	@OneToMany(
		mappedBy = "post",
		cascade = [CascadeType.ALL],
		orphanRemoval = true,
		fetch = FetchType.LAZY
	)
	@JsonManagedReference(value = "comments-post")
	val comments: MutableList<Comment> = mutableListOf(),
) {
	fun addComment(comment: Comment) {
		this.comments.add(comment)
		comment.post = this
	}

	fun removeComment(comment: Comment) {
		this.comments.remove(comment)
		comment.post = null
	}
}