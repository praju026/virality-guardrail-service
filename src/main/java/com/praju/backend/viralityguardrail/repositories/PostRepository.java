package com.praju.backend.viralityguardrail.repositories;

import com.praju.backend.viralityguardrail.entities.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post,Long> {
}
