package com.example.advancedblog.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.advancedblog.entity.Post;

public interface PostRepository extends JpaRepository<Post, Long> {}
