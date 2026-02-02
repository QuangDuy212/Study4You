package com.englishskillstudio.dto.test;

import com.englishskillstudio.util.TestStatus;
import com.englishskillstudio.util.TestType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TestDto {
    private Long id;
    private String title;
    private TestType type;
    private Integer durationMinutes;
    private TestStatus status;
    private String createdByName;
    private LocalDateTime createdAt;
    private Integer totalParts;
    private Integer totalQuestions;
}
