package com.englishskillstudio.dto.question;

import com.englishskillstudio.util.Difficulty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionRequest {

    @NotBlank(message = "Content is required")
    private String content;

    private String imageUrl;

    private String audioUrl;

    @NotNull(message = "Difficulty is required")
    private Difficulty difficulty;

    @NotNull(message = "Score is required")
    private Integer score;

    private List<OptionRequest> options;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OptionRequest {
        @NotBlank(message = "Label is required")
        private String label;

        @NotBlank(message = "Content is required")
        private String content;

        @NotNull(message = "isCorrect is required")
        private Boolean isCorrect;
    }
}
