package com.internal.chms.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "assessment_result")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class AssessmentResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "result_id")
    private int resultId;

    @Column(name = "drive_student_id")
    private int driveStudentId;

    @Column(name = "final_score")
    private int finalScore;

    @Column(name = "result_status")
    private String resultStatus;

    @Column(name = "evaluated_at")
    private String evaluatedAt;

}
