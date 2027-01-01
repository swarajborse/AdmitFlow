
package com.admitflow.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.admitflow.entity.Staff;
import com.admitflow.service.StaffService;

@RestController
@RequestMapping("/api/staff")
public class StaffController {

    private final StaffService staffService;

    public StaffController(StaffService staffService) {
        this.staffService = staffService;
    }

    @GetMapping
    public List<Staff> getAllStaff(
            @RequestHeader("X-Institution-Id") Long institutionId) {
        return staffService.getAllStaff(institutionId);
    }

    @GetMapping("/{staffId}")
    public Staff getStaff(
            @PathVariable Long staffId,
            @RequestHeader("X-Institution-Id") Long institutionId) {
        return staffService.getStaff(staffId, institutionId);
    }
}

