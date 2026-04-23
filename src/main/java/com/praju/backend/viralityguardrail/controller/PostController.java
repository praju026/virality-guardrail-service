package com.praju.backend.viralityguardrail.controller;

import com.praju.backend.viralityguardrail.entities.Comment;
import com.praju.backend.viralityguardrail.entities.Post;
import com.praju.backend.viralityguardrail.repositories.PostRepository;
import com.praju.backend.viralityguardrail.service.CommentService;
import com.praju.backend.viralityguardrail.service.ViralityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostRepository postRepository;
    private final CommentService commentService;
    private final ViralityService viralityService;
    @PostMapping
    public Post createPost(@RequestBody Post post) {
        return postRepository.save(post);
    }
    @PostMapping("/{postId}/like")
    public ResponseEntity<?> likePost(@PathVariable Long postId) {
        viralityService.updateScore(postId, "LIKE");
        return ResponseEntity.ok("Liked");
    }

    @PostMapping("/{postId}/comments")
    public ResponseEntity<?> addComment(
            @PathVariable Long postId,
            @RequestParam Long userId,
            @RequestBody Comment comment,
            @RequestParam boolean isBot
    ) {
        return ResponseEntity.ok(
                commentService.addComment(postId, comment, isBot,userId)
        );
    }
}
