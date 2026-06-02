package com.example.exercise2.service;

import com.example.exercise2.model.Post;
import com.example.exercise2.model.PostComment;
import com.example.exercise2.repository.PostCommentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PostCommentService {
    private PostCommentRepository postCommentRepository;

    public PostCommentService(PostCommentRepository postCommentRepository) {
        this.postCommentRepository = postCommentRepository;
    }

    public PostComment savePostComment(PostComment postComment) {
        return postCommentRepository.save(postComment);
    }

    public List<PostComment> getByDateBefore(LocalDate date) {
        return postCommentRepository.findAllByDateBefore(date);
    }

    public List<PostComment> getByPostAndDate(Post post, LocalDate date) {
        return postCommentRepository.findAllByPostAndDateAfter(post, date);
    }

    public List<PostComment> getByText(String text) {
        return postCommentRepository.findAllByTextContainingIgnoreCase(text);
    }


}
