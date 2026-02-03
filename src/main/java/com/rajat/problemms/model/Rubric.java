package com.rajat.problemms.model;

import com.rajat.problemms.dto.RubricRequest;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "rubrics")
public class Rubric {

    @Id
    private String id;

    @Column(nullable = false)
    private String service;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb", nullable = false)
    private String dimensions;

    @Column(name = "score_min", nullable = false)
    private Integer scoreMin;

    @Column(name = "score_max", nullable = false)
    private Integer scoreMax;

    @Column(name = "created_at", updatable = false)
    private Instant createdAt = Instant.now();

    public void updateFrom(RubricRequest request) {
        this.service = request.service();
        this.dimensions = request.dimensions();
        this.scoreMin = request.scoreMin();
        this.scoreMax = request.scoreMax();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Rubric rubric = (Rubric) o;
        return id.equals(rubric.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return "Rubric{" +
                "id='" + id + '\'' +
                ", service='" + service + '\'' +
                ", dimensions='" + dimensions + '\'' +
                ", scoreMin=" + scoreMin +
                ", scoreMax=" + scoreMax +
                ", createdAt=" + createdAt +
                '}';
    }
}
