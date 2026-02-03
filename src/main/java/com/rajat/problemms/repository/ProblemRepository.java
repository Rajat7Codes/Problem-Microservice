package com.rajat.problemms.repository;

import com.rajat.problemms.model.Problem;
import com.rajat.problemms.model.ProblemKey;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProblemRepository
        extends JpaRepository<Problem, ProblemKey> {

    List<Problem> findByStatus(String status);
}

