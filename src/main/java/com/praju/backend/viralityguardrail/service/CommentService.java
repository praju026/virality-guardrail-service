package com.praju.backend.viralityguardrail.service;

import com.praju.backend.viralityguardrail.entities.Comment;
import com.praju.backend.viralityguardrail.repositories.CommentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class CommentService {
    private final CommentRepository commentRepository;
    private final ViralityService viralityService;
    private final GuardrailService guardrailService;
    private final NotificationService notificationService;

    public Comment addComment(Long postId , Comment comment, boolean isBot,Long userId){

        if(isBot){
            guardrailService.horizontalCap(postId);
            guardrailService.checkCooldown(comment.getAuthorId(),userId);
        }
        guardrailService.verticalCap(comment.getDepthLevel());


        Comment savedComment = commentRepository.save(comment);
        viralityService.updateScore(postId,isBot ? "BOT_REPLY" : "COMMENT");
        if (isBot) {
            notificationService.handleNotification(userId,
                    "Bot " + comment.getAuthorId() + " replied to your post");
        }
        return savedComment;
    }

}
