package com.praju.backend.viralityguardrail.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
public class Comment {
    @Id@GeneratedValue
    private long id;
    private long postId;
    private long authorId;
    private String content;
    private int depthLevel;
    private LocalDateTime createdAt = LocalDateTime.now();
}
