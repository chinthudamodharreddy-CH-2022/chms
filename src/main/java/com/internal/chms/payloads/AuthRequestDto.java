package com.internal.chms.payloads;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AuthRequestDto {

    @NotBlank(message = "userName cannot be empty or blank")
    private String username;
    @NotBlank(message = "password cannot be empty or blank")
    private String password;
}
