package com.englishskillstudio.service;

import com.englishskillstudio.dto.admin.AnalyticsOverviewDto;
import com.englishskillstudio.repository.*;
import com.englishskillstudio.util.TestStatus;
import com.englishskillstudio.util.UserStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final UserRepository userRepository;
    private final TestRepository testRepository;
    private final TestAttemptRepository attemptRepository;
    private final QuestionRepository questionRepository;

    public AnalyticsOverviewDto getOverview() {
        var allUsers = userRepository.findAll();
        var activeUsers = allUsers.stream()
                .filter(u -> u.getStatus() == UserStatus.ACTIVE)
                .count();

        var allTests = testRepository.findAll();
        var activeTests = testRepository.findByStatus(TestStatus.ACTIVE).size();

        var allAttempts = attemptRepository.findAll();
        var completedAttempts = allAttempts.stream()
                .filter(a -> a.getCompleted())
                .count();

        var avgScore = allAttempts.stream()
                .filter(a -> a.getTotalScore() != null)
                .mapToDouble(a -> a.getTotalScore())
                .average()
                .orElse(0.0);

        var totalQuestions = questionRepository.count();

        return AnalyticsOverviewDto.builder()
                .totalUsers(allUsers.size())
                .activeUsers((int) activeUsers)
                .totalTests(allTests.size())
                .activeTests(activeTests)
                .totalAttempts(allAttempts.size())
                .completedAttempts((int) completedAttempts)
                .averageScore(avgScore)
                .totalQuestions((int) totalQuestions)
                .build();
    }
}
