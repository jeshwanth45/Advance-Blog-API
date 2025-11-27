package com.example.advancedblog.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.advancedblog.entity.Tag;

public interface TagRepository extends JpaRepository<Tag, Long> {}
