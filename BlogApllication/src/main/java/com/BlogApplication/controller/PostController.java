package com.BlogApplication.controller;

import com.BlogApplication.DTO.PostDto;
import com.BlogApplication.entities.Post;
import com.BlogApplication.payload.ResponseBuilder;
import com.BlogApplication.service.PostService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/v1/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping("/create")
    public ResponseEntity<?> createPost(@Valid @RequestBody PostDto postDto) {
        try {
            Post createdPost = postService.createPost(postDto);
            return ResponseBuilder.success(
                    createdPost,
                    "Post created successfully"
            );
        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Something went wrong while creating post: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllPosts() {
        try {
            List<Post> posts = postService.getAllPosts();
            return ResponseBuilder.success(
                    posts,
                    "Posts retrieved successfully"
            );
        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Something went wrong while retrieving posts: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPostById(@PathVariable Integer id) {
        try {
            Post post = postService.getPostById(id);
            if (post == null) {
                return ResponseBuilder.error(
                        "Post not found with id: " + id,
                        HttpStatus.NOT_FOUND
                );
            }
            return ResponseBuilder.success(
                    post,
                    "Post retrieved successfully"
            );
        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Something went wrong while retrieving post: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getPostsByUserId(@PathVariable Integer userId) {
        try {
            List<Post> posts = postService.getPostsByUserId(userId);
            return ResponseBuilder.success(
                    posts,
                    "Posts retrieved successfully for user: " + userId
            );
        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Something went wrong while retrieving posts: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<?> getPostsByCategoryId(@PathVariable Integer categoryId) {
        try {
            List<Post> posts = postService.getPostsByCategoryId(categoryId);
            return ResponseBuilder.success(
                    posts,
                    "Posts retrieved successfully for category: " + categoryId
            );
        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Something went wrong while retrieving posts: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updatePost(@PathVariable Integer id, @Valid @RequestBody PostDto postDto) {
        try {
            Post updatedPost = postService.updatePost(postDto, id);
            if (updatedPost == null) {
                return ResponseBuilder.error(
                        "Post not found with id: " + id,
                        HttpStatus.NOT_FOUND
                );
            }
            return ResponseBuilder.success(
                    updatedPost,
                    "Post updated successfully"
            );
        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Something went wrong while updating post: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletePost(@PathVariable Integer id) {
        try {
            boolean deleted = postService.deletePost(id);
            if (!deleted) {
                return ResponseBuilder.error(
                        "Post not found with id: " + id,
                        HttpStatus.NOT_FOUND
                );
            }
            return ResponseBuilder.success(
                    null,
                    "Post deleted successfully"
            );
        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Something went wrong while deleting post: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }
}

