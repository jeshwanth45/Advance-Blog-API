package com.example.advancedblog.entity;

import jakarta.persistence.*;

@Entity
public class Comment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length=2000)
    private String message;

    @ManyToOne
    private User author;

    @ManyToOne
    private Post post;

    // getters/setters
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public String getMessage(){return message;}
    public void setMessage(String message){this.message=message;}
    public User getAuthor(){return author;}
    public void setAuthor(User author){this.author=author;}
    public Post getPost(){return post;}
    public void setPost(Post post){this.post=post;}
}
