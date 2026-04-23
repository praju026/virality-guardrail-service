package com.praju.backend.viralityguardrail.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
@Entity
@Data
public class Users {
    @Id @GeneratedValue
    private long id;
    private String username;
    private boolean isPremium;
}
