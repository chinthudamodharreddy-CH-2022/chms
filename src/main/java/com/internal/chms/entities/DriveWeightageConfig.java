package com.internal.chms.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "drive_weightage_config")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class DriveWeightageConfig {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "config_id")
    private int configId;

    @Column(name = "drive_id")
    private int driveId;

    @Column(name = "category_id")
    private int categoryId;

    @Column(name = "section_id")
    private int sectionId;

    @Column(name = "weightage_percentage")
    private double weightagePercentage;

    @Column(name = "cutoff_percentage")
    private double cutoffPercentage;


}
