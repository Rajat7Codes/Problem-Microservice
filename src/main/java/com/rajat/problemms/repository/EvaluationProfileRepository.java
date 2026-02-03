package com.rajat.problemms.repository;

import com.rajat.problemms.model.EvaluationProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface EvaluationProfileRepository extends JpaRepository<EvaluationProfile, UUID> {

    Optional<EvaluationProfile> findByProblemIdAndProblemVersionAndService(String problemId, Integer problemVersion, String service);
}

