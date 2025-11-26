package com.BlogApplication.service;

import com.BlogApplication.DTO.PostDto;
import com.BlogApplication.Repo.PostRepo;
import com.BlogApplication.Repo.UserRepo;
import com.BlogApplication.Repo.CategoryRepo;
import com.BlogApplication.entities.Post;
import com.BlogApplication.entities.Users;
import com.BlogApplication.entities.Category;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {
    private final PostRepo postRepo;
    private final UserRepo userRepo;
    private final CategoryRepo categoryRepo;

    public PostService(PostRepo postRepo, UserRepo userRepo, CategoryRepo categoryRepo) {
        this.postRepo = postRepo;
        this.userRepo = userRepo;
        this.categoryRepo = categoryRepo;
    }

    public Post createPost(PostDto postDto) {
        Users user = userRepo.findById(postDto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + postDto.getUserId()));
        
        Category category = categoryRepo.findById(postDto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + postDto.getCategoryId()));

        Post post = new Post();
        post.setTitle(postDto.getTitle());
        post.setContent(postDto.getContent());
        post.setImage(postDto.getImage());
        post.setUser(user);
        post.setCategory(category);

        return postRepo.save(post);
    }

    public List<Post> getAllPosts() {
        return postRepo.findAll();
    }

    public Post getPostById(Integer id) {
        return postRepo.findById(id).orElse(null);
    }

    public List<Post> getPostsByUserId(Integer userId) {
        return postRepo.findByUser_Id(userId);
    }

    public List<Post> getPostsByCategoryId(Integer categoryId) {
        return postRepo.findByCategory_Id(categoryId);
    }

    public Post updatePost(PostDto postDto, Integer id) {
        Post existingPost = postRepo.findById(id).orElse(null);

        if (existingPost == null) {
            return null;
        }

        if (postDto.getTitle() != null && !postDto.getTitle().isBlank()) {
            existingPost.setTitle(postDto.getTitle());
        }
        if (postDto.getContent() != null && !postDto.getContent().isBlank()) {
            existingPost.setContent(postDto.getContent());
        }
        if (postDto.getImage() != null) {
            existingPost.setImage(postDto.getImage());
        }
        if (postDto.getUserId() != null) {
            Users user = userRepo.findById(postDto.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + postDto.getUserId()));
            existingPost.setUser(user);
        }
        if (postDto.getCategoryId() != null) {
            Category category = categoryRepo.findById(postDto.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found with id: " + postDto.getCategoryId()));
            existingPost.setCategory(category);
        }

        return postRepo.save(existingPost);
    }

    public boolean deletePost(Integer id) {
        if (postRepo.existsById(id)) {
            postRepo.deleteById(id);
            return true;
        }
        return false;
    }
}

