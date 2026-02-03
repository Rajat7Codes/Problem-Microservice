package com.rajat.problemms.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "evaluation_profiles")
public class EvaluationProfile {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "problem_id", nullable = false)
    private String problemId;

    @Column(name = "problem_version", nullable = false)
    private Integer problemVersion;

    @Column(nullable = false)
    private String service;

    @Column(name = "rubric_id", nullable = false)
    private String rubricId;

    @Column(name = "created_at", updatable = false)
    private Instant createdAt = Instant.now();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof EvaluationProfile that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "EvaluationProfile{" +
                "id=" + id +
                ", problemId='" + problemId + '\'' +
                ", problemVersion=" + problemVersion +
                ", service='" + service + '\'' +
                ", rubricId='" + rubricId + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}

