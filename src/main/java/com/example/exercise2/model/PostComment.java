package com.example.exercise2.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class PostComment {
    // PostComment table should have: id, text, date
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String text;
    private LocalDate date;

    @Override
    public String toString() {
        return "PostComment{" +
                "id=" + id +
                ", text='" + text + '\'' +
                ", date=" + date +
                ", post=" + post +
                '}';
    }

    public PostComment() {
    }

    @ManyToOne
    private Post post;

    public PostComment(String text, LocalDate date, Post post) {
        this.text = text;
        this.date = date;
        this.post = post;
    }

    public Long getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Post getPost() {
        return post;
    }

    public void setPost(Post post) {
        this.post = post;
    }
}
