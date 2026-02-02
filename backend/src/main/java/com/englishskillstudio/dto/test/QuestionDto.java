package com.englishskillstudio.dto.test;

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
public class QuestionDto {
    private Long id;
    private String content;
    private String imageUrl;
    private String audioUrl;
    private Difficulty difficulty;
    private Integer score;
    private List<OptionDto> options;
}
