
package com.admitflow.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.admitflow.entity.Staff;
import com.admitflow.repository.StaffRepository;

@Service
public class StaffService {

    private final StaffRepository staffRepository;

    public StaffService(StaffRepository staffRepository) {
        this.staffRepository = staffRepository;
    }

    public List<Staff> getAllStaff(Long institutionId) {
        return staffRepository.findAllByInstitutionId(institutionId);
    }

    public Staff getStaff(Long staffId, Long institutionId) {
        return staffRepository
                .findByIdAndInstitutionId(staffId, institutionId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Staff not found"));
    }
}

