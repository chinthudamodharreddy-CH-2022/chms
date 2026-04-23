package com.internal.chms.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Year;
import java.util.Date;

@Entity
@Table(name = "drive_details")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class DriveDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "drive_id")
    private Integer DriveId;

    @Column(name = "drive_name")
    private String DriveName;

    @Column(name = "drive_date")
    private LocalDate DriveDate;

    @Column(name = "drive_year")
    private Integer DriveYear;

    @PrePersist
    public void calculateYear(){
        if(DriveDate != null){
            DriveYear = DriveDate.getYear();
        }
    }

    @Column(name = "status")
    private String Status;

    @Column(name = "created_by")
    private String CreatedBy;

    @Column(name = "created_at")
    private LocalDateTime CreatedAt = LocalDateTime.now();

}
