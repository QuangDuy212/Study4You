package com.englishskillstudio.repository;

import com.englishskillstudio.domain.SpeakingSubmission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SpeakingSubmissionRepository extends JpaRepository<SpeakingSubmission, Long> {
    List<SpeakingSubmission> findByUserId(Long userId);
    List<SpeakingSubmission> findByQuestionId(Long questionId);
}
