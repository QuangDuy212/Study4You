package com.englishskillstudio.dto.admin;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnalyticsOverviewDto {
    private Integer totalUsers;
    private Integer activeUsers;
    private Integer totalTests;
    private Integer activeTests;
    private Integer totalAttempts;
    private Integer completedAttempts;
    private Double averageScore;
    private Integer totalQuestions;
}
