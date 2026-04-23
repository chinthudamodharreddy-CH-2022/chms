package com.internal.chms.services.impl;

import com.internal.chms.entities.DriveDetails;
import com.internal.chms.payloads.DriveDetailsDto;
import com.internal.chms.repositories.DriveDetailsRepo;
import com.internal.chms.services.DriveDetailsService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

@Service
public class DriveDetailsImpl implements DriveDetailsService {
    @Autowired
    private DriveDetailsRepo driveDetailsRepo;

    @Autowired
    private ModelMapper modelMapper;
    @Override
    public DriveDetailsDto createDrive(DriveDetailsDto driveDetailsDto) {
        DriveDetails driveDetailsInput = this.modelMapper.map(driveDetailsDto, DriveDetails.class);
        DriveDetails createdDriveDetails = this.driveDetailsRepo.save(driveDetailsInput);
        return this.modelMapper.map(createdDriveDetails, DriveDetailsDto.class);
    }
}
