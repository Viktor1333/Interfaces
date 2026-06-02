package com.example.exercise2.service;

import com.example.exercise2.model.Post;
import com.example.exercise2.model.PostComment;
import com.example.exercise2.repository.PostRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(PostService postService, PostCommentService postCommentService, PostRepository postRepository) {
        return args -> {

            Post post1 = new Post("First post", LocalDate.of(2025, 04, 25));
            Post post2 = new Post("Second post", LocalDate.of(2025, 04, 15));

            postService.savePost(post1);
            postService.savePost(post2);


            PostComment comment1 = new PostComment("First comment for first post",LocalDate.of(2025, 04, 25),post1);
            PostComment comment2 = new PostComment("Second comment for first post",LocalDate.of(2025, 04, 27),post1);
            PostComment comment3 = new PostComment("First comment for second post",LocalDate.of(2025, 04, 28),post2);
            PostComment comment4 = new PostComment("another comment for second post",LocalDate.of(2025, 04, 30),post2);

            postCommentService.savePostComment(comment1);
            postCommentService.savePostComment(comment2);
            postCommentService.savePostComment(comment3);
            postCommentService.savePostComment(comment4);

            // 2 posts
            // 4 comments

            List<Post> firstPost = postService.findByText("First post");
            System.out.println("posts containing text: \"First post\"");
            for (int i = 0; i < firstPost.size(); i++) {
                System.out.println(firstPost.get(i));
            }

            List<PostComment> comments1 = postCommentService.getByDateBefore(LocalDate.of(2025, 4, 28));
            System.out.println("comments before date: 2025-04-28");
            for (int i = 0; i < comments1.size(); i++) {
                System.out.println(comments1.get(i));
            }

            List<PostComment> comments2 = postCommentService.getByPostAndDate(post1, LocalDate.of(2025, 4, 26));
            System.out.println("comments for post1 and date after: 2025-04-26");
            for (int i = 0; i < comments2.size(); i++) {
                System.out.println(comments2.get(i));
            }

            List<PostComment> comments3 = postCommentService.getByText("first comment");
            System.out.println("comments containing text: \"first comment\"");
            for (int i = 0; i < comments3.size(); i++) {
                System.out.println(comments3.get(i));
            }
        };
    }

}
