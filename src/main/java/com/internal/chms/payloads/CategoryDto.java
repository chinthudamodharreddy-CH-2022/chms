package com.internal.chms.payloads;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CategoryDto {


    private Integer categoryId;

    @NotBlank(message = "category cant be empty")
    @Size(min = 2, message = "category number cant be less than 2 digits")
    private String categoryName;

    @NotBlank(message = "ctc cant be empty")
    @Min(value = 400000, message = "ctc cant be less than 4 lakhs")
    @Max(value = 800000, message = "ctc cant be more than 8 lakhs")
    private Integer ctc;
}
