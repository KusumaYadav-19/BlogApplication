package com.BlogApplication.service;

import com.BlogApplication.DTO.CommentDto;
import com.BlogApplication.Repo.CommentRepo;
import com.BlogApplication.Repo.PostRepo;
import com.BlogApplication.entities.Comments;
import com.BlogApplication.entities.Post;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {
    private final CommentRepo commentRepo;
    private final PostRepo postRepo;

    public CommentService(CommentRepo commentRepo, PostRepo postRepo) {
        this.commentRepo = commentRepo;
        this.postRepo = postRepo;
    }

    public Comments createComment(CommentDto commentDto) {
        Post post = postRepo.findById(commentDto.getPostId())
                .orElseThrow(() -> new RuntimeException("Post not found with id: " + commentDto.getPostId()));

        Comments comment = new Comments();
        comment.setMessage(commentDto.getMessage());
        comment.setPost(post);

        return commentRepo.save(comment);
    }

    public List<Comments> getAllComments() {
        return commentRepo.findAll();
    }

    public Comments getCommentById(Integer id) {
        return commentRepo.findById(id).orElse(null);
    }

    public List<Comments> getCommentsByPostId(Integer postId) {
        return commentRepo.findByPost_Id(postId);
    }

    public Comments updateComment(CommentDto commentDto, Integer id) {
        Comments existingComment = commentRepo.findById(id).orElse(null);

        if (existingComment == null) {
            return null;
        }

        if (commentDto.getMessage() != null && !commentDto.getMessage().isBlank()) {
            existingComment.setMessage(commentDto.getMessage());
        }
        if (commentDto.getPostId() != null) {
            Post post = postRepo.findById(commentDto.getPostId())
                    .orElseThrow(() -> new RuntimeException("Post not found with id: " + commentDto.getPostId()));
            existingComment.setPost(post);
        }

        return commentRepo.save(existingComment);
    }

    public boolean deleteComment(Integer id) {
        if (commentRepo.existsById(id)) {
            commentRepo.deleteById(id);
            return true;
        }
        return false;
    }
}

