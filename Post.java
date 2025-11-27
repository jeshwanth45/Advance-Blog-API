package com.example.advancedblog.entity;

import jakarta.persistence.*;
import java.util.Set;
import java.util.HashSet;

@Entity
public class Post {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;

    @Column(length=5000)
    private String content;

    @ManyToOne
    private User author;

    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Comment> comments = new HashSet<>();

    @ManyToMany
    @JoinTable(name = "post_tags", joinColumns = @JoinColumn(name = "post_id"), inverseJoinColumns = @JoinColumn(name = "tag_id"))
    private Set<Tag> tags = new HashSet<>();

    // getters/setters
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public String getTitle(){return title;}
    public void setTitle(String title){this.title=title;}
    public String getContent(){return content;}
    public void setContent(String content){this.content=content;}
    public User getAuthor(){return author;}
    public void setAuthor(User author){this.author=author;}
    public Set<Comment> getComments(){return comments;}
    public void setComments(Set<Comment> comments){this.comments=comments;}
    public Set<Tag> getTags(){return tags;}
    public void setTags(Set<Tag> tags){this.tags=tags;}
}
