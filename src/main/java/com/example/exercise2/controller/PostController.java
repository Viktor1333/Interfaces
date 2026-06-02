package com.example.exercise2.controller;

import com.example.exercise2.model.Post;
import com.example.exercise2.service.PostService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class PostController {
    private PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/posts/by-text")
    public List<Post> getByText() {
        return postService.findByText("First post");
    }
}
