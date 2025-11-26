package com.BlogApplication.controller;

import com.BlogApplication.DTO.CommentDto;
import com.BlogApplication.entities.Comments;
import com.BlogApplication.payload.ResponseBuilder;
import com.BlogApplication.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/v1/comments")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping("/create")
    public ResponseEntity<?> createComment(@Valid @RequestBody CommentDto commentDto) {
        try {
            Comments createdComment = commentService.createComment(commentDto);
            return ResponseBuilder.success(
                    createdComment,
                    "Comment created successfully"
            );
        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Something went wrong while creating comment: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllComments() {
        try {
            List<Comments> comments = commentService.getAllComments();
            return ResponseBuilder.success(
                    comments,
                    "Comments retrieved successfully"
            );
        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Something went wrong while retrieving comments: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCommentById(@PathVariable Integer id) {
        try {
            Comments comment = commentService.getCommentById(id);
            if (comment == null) {
                return ResponseBuilder.error(
                        "Comment not found with id: " + id,
                        HttpStatus.NOT_FOUND
                );
            }
            return ResponseBuilder.success(
                    comment,
                    "Comment retrieved successfully"
            );
        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Something went wrong while retrieving comment: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @GetMapping("/post/{postId}")
    public ResponseEntity<?> getCommentsByPostId(@PathVariable Integer postId) {
        try {
            List<Comments> comments = commentService.getCommentsByPostId(postId);
            return ResponseBuilder.success(
                    comments,
                    "Comments retrieved successfully for post: " + postId
            );
        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Something went wrong while retrieving comments: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateComment(@PathVariable Integer id, @Valid @RequestBody CommentDto commentDto) {
        try {
            Comments updatedComment = commentService.updateComment(commentDto, id);
            if (updatedComment == null) {
                return ResponseBuilder.error(
                        "Comment not found with id: " + id,
                        HttpStatus.NOT_FOUND
                );
            }
            return ResponseBuilder.success(
                    updatedComment,
                    "Comment updated successfully"
            );
        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Something went wrong while updating comment: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteComment(@PathVariable Integer id) {
        try {
            boolean deleted = commentService.deleteComment(id);
            if (!deleted) {
                return ResponseBuilder.error(
                        "Comment not found with id: " + id,
                        HttpStatus.NOT_FOUND
                );
            }
            return ResponseBuilder.success(
                    null,
                    "Comment deleted successfully"
            );
        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Something went wrong while deleting comment: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }
}

