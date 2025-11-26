package com.BlogApplication.Repo;

import com.BlogApplication.entities.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepo extends JpaRepository<Post, Integer> {
    List<Post> findByUser_Id(Integer userId);
    List<Post> findByCategory_Id(Integer categoryId);
}

