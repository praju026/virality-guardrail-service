package com.praju.backend.viralityguardrail.repositories;

import com.praju.backend.viralityguardrail.entities.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment,Long> {
}
