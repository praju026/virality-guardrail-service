package com.praju.backend.viralityguardrail.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
@Entity
@Data
public class Bot {
    @Id@GeneratedValue
    private long id;
    private String name;
    private String personaDescription;
}
