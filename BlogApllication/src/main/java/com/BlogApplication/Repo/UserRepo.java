package com.BlogApplication.Repo;

import com.BlogApplication.entities.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface  UserRepo extends JpaRepository<Users, Integer> {
    java.util.Optional<Users> findByEmail(String email);
}
