package com.englishskillstudio.dto.test;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OptionDto {
    private Long id;
    private String label;
    private String content;
    // Note: isCorrect is NOT included in user-facing responses for security
}
