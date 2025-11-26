package com.BlogApplication.Repo;

import com.BlogApplication.entities.Comments;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepo extends JpaRepository<Comments, Integer> {
    List<Comments> findByPost_Id(Integer postId);
}

