package org.latesoft.feedflow.model

import com.fasterxml.jackson.annotation.JsonIgnore
import com.fasterxml.jackson.annotation.JsonManagedReference
import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.OneToMany
import jakarta.persistence.Table

@Entity
@Table(name = "users")
class User(
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	val id: Long? = null,
	@Column(name = "username", nullable = false, unique = true)
	val username: String,
	@Column(name = "password", nullable = false)
	@JsonIgnore
	val password: String,
	@Enumerated(EnumType.STRING)
	@Column(name = "role", nullable = false)
	val role: Role,
	@OneToMany(
		mappedBy = "user",
		cascade = [CascadeType.ALL],
		orphanRemoval = true,
		fetch = FetchType.LAZY
	)
	@JsonManagedReference(value = "user-posts")
	val posts: MutableList<Post> = mutableListOf(),
	@OneToMany(
		mappedBy = "user",
		cascade = [CascadeType.ALL],
		orphanRemoval = true,
		fetch = FetchType.LAZY
	)
	@JsonManagedReference(value = "user-comments")
	val comments: MutableList<Comment> = mutableListOf(),
) {
	fun addPost(post: Post) {
		posts.add(post)
		post.user = this
	}

	fun removePost(post: Post) {
		posts.remove(post)
		post.user = null
	}

	fun addComment(comment: Comment) {
		comments.add(comment)
		comment.user = this
	}

	fun removeComment(comment: Comment) {
		comments.remove(comment)
		comment.user = null
	}
}