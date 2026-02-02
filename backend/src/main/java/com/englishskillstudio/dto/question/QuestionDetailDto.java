package com.englishskillstudio.dto.question;

import com.englishskillstudio.util.Difficulty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionDetailDto {
    private Long id;
    private String content;
    private String imageUrl;
    private String audioUrl;
    private Difficulty difficulty;
    private Integer score;
    private Long partId;
    private String partDescription;
    private List<OptionDetailDto> options;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OptionDetailDto {
        private Long id;
        private String label;
        private String content;
        private Boolean isCorrect;
    }
}
