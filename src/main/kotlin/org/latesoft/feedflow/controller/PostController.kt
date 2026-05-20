package org.latesoft.feedflow.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.latesoft.feedflow.model.Post
import org.latesoft.feedflow.model.request.PostRequest
import org.latesoft.feedflow.service.PostService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/posts")
@Tag(name = "Posts")
class PostController(private val postService: PostService) {
	@Operation(summary = "Get posts by user ID")
	@GetMapping("/{userId}")
	fun getPostsByUserId(@PathVariable userId: Long): ResponseEntity<List<Post>> =
		ResponseEntity.ok(postService.getAllByUserId(userId))

	@Operation(summary = "Create new post")
	@PostMapping
	fun createPost(@Valid @RequestBody request: PostRequest): ResponseEntity<Post> =
		ResponseEntity.ok(postService.createPost(request.title, request.body))

	@Operation(summary = "Update post")
	@PutMapping("/{postId}")
	fun updatePost(@PathVariable postId: Long, @Valid @RequestBody request: PostRequest): ResponseEntity<Post> =
		ResponseEntity.ok(postService.updatePost(postId, request.title, request.body))

	@Operation(summary = "Delete post")
	@DeleteMapping("/{postId}")
	fun deletePost(@PathVariable postId: Long): ResponseEntity<Unit> {
		postService.deletePost(postId)
		return ResponseEntity.noContent().build()
	}
}