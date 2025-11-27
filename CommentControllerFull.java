package com.example.advancedblog.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.advancedblog.entity.Comment;
import com.example.advancedblog.service.CommentService;
import java.util.List;

@RestController
@RequestMapping("/api/comments")
@CrossOrigin
public class CommentControllerFull {
    @Autowired private CommentService commentService;

    @PostMapping
    public Comment create(@RequestBody Comment c){ return commentService.create(c); }

    @GetMapping
    public List<Comment> all(){ return commentService.all(); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){ commentService.delete(id); }
}
