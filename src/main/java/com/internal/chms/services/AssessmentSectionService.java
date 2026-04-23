package com.internal.chms.services;

import com.internal.chms.entities.AssessmentSection;
import com.internal.chms.payloads.AssessmentSectionDto;

import java.util.List;

public interface AssessmentSectionService {
    public AssessmentSectionDto createAssessmentSection(AssessmentSectionDto assessmentSectionDto);

    public AssessmentSectionDto updateAssessmentSection(Integer assessmentSectionId ,AssessmentSectionDto assessmentSectionDto);

    public AssessmentSectionDto getAssessmentSectionById(Integer assessmentSectionId);

    public List<AssessmentSectionDto> getAllAssessmentSections();

    public void deleteAssessmentSection(Integer assessmentSectionId);



}
