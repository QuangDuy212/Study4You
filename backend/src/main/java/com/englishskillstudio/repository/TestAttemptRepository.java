package com.englishskillstudio.repository;

import com.englishskillstudio.domain.TestAttempt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestAttemptRepository extends JpaRepository<TestAttempt, Long> {
    List<TestAttempt> findByUserId(Long userId);
    List<TestAttempt> findByUserIdOrderByStartTimeDesc(Long userId);
    List<TestAttempt> findByUserIdAndCompleted(Long userId, Boolean completed);
    List<TestAttempt> findByTestId(Long testId);
}
