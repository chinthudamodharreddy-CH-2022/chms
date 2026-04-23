package com.internal.chms.controller;

import com.internal.chms.payloads.AssessmentSectionDto;
import com.internal.chms.services.AssessmentSectionService;
import com.internal.chms.services.impl.AssessmentSectionServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/assessmentSection")
public class AssessmentSectionController {

    @Autowired
    private AssessmentSectionService assessmentSectionService;

    @PostMapping("/createAssessmentSection")
    public ResponseEntity<AssessmentSectionDto> createAssessmentSection(@Valid @RequestBody AssessmentSectionDto assessmentSectionDto){
        AssessmentSectionDto newAssessmentSection = this.assessmentSectionService.createAssessmentSection(assessmentSectionDto);
        return new ResponseEntity<>(newAssessmentSection, HttpStatus.CREATED);
    }

}
