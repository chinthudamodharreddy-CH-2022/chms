package com.internal.chms.payloads;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Year;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class DriveDetailsDto {
    @NotBlank(message = "drive name cannot be empty")
    private String DriveName;

    @NotNull(message = "driveDate cant be empty")
    @FutureOrPresent(message = "drive date must be today or future")
    private LocalDate DriveDate;

//    @NotNull(message = "drive year cant be empty")
//    private Year DriveYear;

    @NotBlank(message = "drive status cant be empty")
    private String Status;

    @NotBlank(message = "created by cant be empty")
    private String CreatedBy;

//    @NotNull(message = "created at cant be empty")
//    private LocalDateTime CreatedAt = LocalDateTime.now();
}
