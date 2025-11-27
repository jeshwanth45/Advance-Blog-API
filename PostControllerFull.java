package com.example.advancedblog.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.advancedblog.entity.Post;
import com.example.advancedblog.service.PostService;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/posts")
@CrossOrigin
public class PostControllerFull {

    @Autowired private PostService postService;

    @PostMapping
    public Post create(@RequestBody Post p){ return postService.create(p); }

    @GetMapping
    public List<Post> all(){ return postService.all(); }

    @GetMapping("/{id}")
    public Optional<Post> get(@PathVariable Long id){ return postService.find(id); }

    @PutMapping("/{id}")
    public Post update(@PathVariable Long id, @RequestBody Post p){ return postService.update(id,p); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){ postService.delete(id); }
}
