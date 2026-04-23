package com.praju.backend.viralityguardrail.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Post {
    @Id@GeneratedValue
    private long id;
    private long authorId;
    private String authorType;
    @Column(length = 100)
    private String content;
    private LocalDateTime createdAt =LocalDateTime.now();
}
