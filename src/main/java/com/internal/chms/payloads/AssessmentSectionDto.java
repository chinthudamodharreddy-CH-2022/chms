package com.internal.chms.payloads;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AssessmentSectionDto {

    private Integer sectionId;

    @NotBlank(message = "sectionName cannot be empty or null")
    private String sectionName;

    @NotNull(message = "maxScore cannot be empty or null")
    @Max(value = 120, message = "individual max score is 29")
    private Integer maxScore;

    @NotBlank(message = "please provide the stage the assessment section belongs too")
    private String stage;
}
