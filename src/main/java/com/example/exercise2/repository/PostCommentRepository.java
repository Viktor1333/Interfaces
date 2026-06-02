package com.example.exercise2.repository;

import com.example.exercise2.model.Post;
import com.example.exercise2.model.PostComment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PostCommentRepository extends JpaRepository<PostComment, Long> {
    List<PostComment> findAllByDateBefore(LocalDate date);
    List<PostComment> findAllByPostAndDateAfter(Post post, LocalDate date);
    List<PostComment> findAllByTextContainingIgnoreCase(String text);
}
