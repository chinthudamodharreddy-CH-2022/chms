package com.internal.chms.controller;

import com.internal.chms.payloads.DriveDetailsDto;
import com.internal.chms.services.DriveDetailsService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/driveDetails")
public class DriveDetailsController {
    @Autowired
    private DriveDetailsService driveDetailsService;
    @PostMapping("/createDrive")
    public ResponseEntity<DriveDetailsDto> createDrive(@Valid @RequestBody DriveDetailsDto driveDetailsDto){
        DriveDetailsDto createdDriveDetails = this.driveDetailsService.createDrive(driveDetailsDto);
        return new ResponseEntity<>(createdDriveDetails, HttpStatus.CREATED);
    }
}
