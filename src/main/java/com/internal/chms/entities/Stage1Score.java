package com.internal.chms.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "stage1_score")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Stage1Score {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "stage1_score_id")
    private int stage1scoreId;

    @Column(name = "drive_student_id")
    private int driveStudentId;

    @Column(name = "section_id")
    private int sectionId;

    @Column(name = "obtainedScore")
    private int obtainedScore;
}
