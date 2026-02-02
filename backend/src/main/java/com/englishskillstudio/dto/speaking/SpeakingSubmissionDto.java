package com.englishskillstudio.dto.speaking;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SpeakingSubmissionDto {
    private Long id;
    private Long questionId;
    private String questionContent;
    private String audioUrl;
    private Double aiScore;
    private String feedback;
    private LocalDateTime createdAt;
}
