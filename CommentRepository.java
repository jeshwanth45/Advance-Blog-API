package com.example.advancedblog.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.advancedblog.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {}
