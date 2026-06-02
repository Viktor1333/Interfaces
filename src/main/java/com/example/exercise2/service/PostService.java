package com.example.exercise2.service;

import com.example.exercise2.model.Post;
import com.example.exercise2.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {
    private PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public Post savePost(Post post) {
        return postRepository.save(post);
    }

    public List<Post> findByText(String text) {
        return postRepository.findAllByTextContainingIgnoreCase(text);
    }
}
