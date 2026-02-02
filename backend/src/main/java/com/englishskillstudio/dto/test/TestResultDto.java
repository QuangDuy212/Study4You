package com.englishskillstudio.dto.test;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TestResultDto {
    private Long attemptId;
    private Integer totalScore;
    private Integer correctAnswers;
    private Integer wrongAnswers;
    private Integer totalQuestions;
    private Double percentage;
    private List<AnswerResultDto> answerResults;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AnswerResultDto {
        private Long questionId;
        private String questionContent;
        private Long selectedOptionId;
        private Long correctOptionId;
        private Boolean isCorrect;
    }
}
