package com.englishskillstudio.dto.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FavoriteDto {
    private Long id;
    private Long testId;
    private String testTitle;
    private String testType;
    private Integer durationMinutes;
    private LocalDateTime createdAt;
}
