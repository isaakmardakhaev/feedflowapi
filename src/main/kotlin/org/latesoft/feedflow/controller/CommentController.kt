package org.latesoft.feedflow.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.latesoft.feedflow.model.Comment
import org.latesoft.feedflow.model.request.CommentRequest
import org.latesoft.feedflow.service.CommentService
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
@RequestMapping("/api/v1/comments")
@Tag(name = "Comments")
class CommentController(private val commentService: CommentService) {
	@Operation(summary = "Get all comments by post ID")
	@GetMapping("/post/{postId}")
	fun getCommentsByPostId(@PathVariable postId: Long): ResponseEntity<List<Comment>> =
		ResponseEntity.ok(commentService.getAllByPostId(postId))

	@Operation(summary = "Create new comment")
	@PostMapping("/post/{postId}")
	fun createComment(@PathVariable postId: Long,
	  @Valid @RequestBody request: CommentRequest): ResponseEntity<Comment> =
		ResponseEntity.ok(commentService.createComment(request.body, postId))

	@Operation(summary = "Update comment")
	@PutMapping("/{id}")
	fun updateComment(@PathVariable id: Long,
	  @Valid @RequestBody request: CommentRequest): ResponseEntity<Comment> =
		ResponseEntity.ok(commentService.updateComment(id, request.body))

	@Operation(summary = "Delete comment")
	@DeleteMapping("/{id}")
	fun deleteComment(@PathVariable id: Long): ResponseEntity<Unit> {
		commentService.deleteComment(id)
		return ResponseEntity.noContent().build()
	}
}