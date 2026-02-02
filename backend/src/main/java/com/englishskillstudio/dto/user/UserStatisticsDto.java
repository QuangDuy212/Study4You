package com.englishskillstudio.dto.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserStatisticsDto {
    private Integer totalAttempts;
    private Integer completedAttempts;
    private Double averageScore;
    private Integer totalCorrectAnswers;
    private Integer totalWrongAnswers;
    private Integer totalTestsTaken;
    private Integer bookmarkedQuestions;
    private Integer favoriteTests;
}
