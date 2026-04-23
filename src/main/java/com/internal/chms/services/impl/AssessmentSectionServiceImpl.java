package com.internal.chms.services.impl;

import com.internal.chms.entities.AssessmentSection;
import com.internal.chms.payloads.AssessmentSectionDto;
import com.internal.chms.repositories.AssessmentSectionRepo;
import com.internal.chms.services.AssessmentSectionService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class AssessmentSectionServiceImpl implements AssessmentSectionService {
    @Autowired
    private AssessmentSectionRepo assessmentSectionRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public AssessmentSectionDto createAssessmentSection(AssessmentSectionDto assessmentSectionDto) {
        AssessmentSection assessmentSection = this.modelMapper.map(assessmentSectionDto, AssessmentSection.class);
        AssessmentSection newAssessmentSection = this.assessmentSectionRepo.save(assessmentSection);
        return this.modelMapper.map(newAssessmentSection, AssessmentSectionDto.class);
    }

    @Override
    public AssessmentSectionDto updateAssessmentSection(Integer assessmentSectionId, AssessmentSectionDto assessmentSectionDto) {
        return null;
    }

    @Override
    public AssessmentSectionDto getAssessmentSectionById(Integer assessmentSectionId) {
        return null;
    }

    @Override
    public List<AssessmentSectionDto> getAllAssessmentSections() {
        return null;
    }

    @Override
    public void deleteAssessmentSection(Integer assessmentSectionId) {

    }
}
