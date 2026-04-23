package com.internal.chms.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "assessment_section")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class AssessmentSection {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "section_id")
    private int sectionId;

    @Column(name = "section_name")
    private String sectionName;

    @Column(name = "max_score")
    private int maxScore;

    @Column(name = "stage")
    private String stage;
}
