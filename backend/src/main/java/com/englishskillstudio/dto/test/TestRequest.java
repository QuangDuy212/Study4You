package com.englishskillstudio.dto.test;

import com.englishskillstudio.util.TestStatus;
import com.englishskillstudio.util.TestType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TestRequest {

    @NotBlank(message = "Title is required")
    private String title;

    @NotNull(message = "Test type is required")
    private TestType type;

    @NotNull(message = "Duration is required")
    @Min(value = 1, message = "Duration must be at least 1 minute")
    private Integer durationMinutes;

    private TestStatus status;
}
