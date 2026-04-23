package com.internal.chms.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "drive_student")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class DriveStudent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "drive_student_id")
    private int driveStudentId;

    @Column(name = "drive_id")
    private int driveId;

    @Column(name = "student_id")
    private int studentId;

    @Column(name = "category_id")
    private int categoryId;

    @Column(name = "current_stage")
    private String currentStage;

    @Column(name = "overall_status")
    private String overallStatus;
}
