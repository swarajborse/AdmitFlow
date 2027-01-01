
package com.admitflow.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.admitflow.entity.Batch;
import com.admitflow.service.BatchService;

@RestController
@RequestMapping("/api/batches")
public class BatchController {

    private final BatchService batchService;

    public BatchController(BatchService batchService) {
        this.batchService = batchService;
    }

    @GetMapping
    public List<Batch> getAllBatches(
            @RequestHeader("X-Institution-Id") Long institutionId) {
        return batchService.getAllBatches(institutionId);
    }

    @GetMapping("/{batchId}")
    public Batch getBatch(
            @PathVariable Long batchId,
            @RequestHeader("X-Institution-Id") Long institutionId) {
        return batchService.getBatch(batchId, institutionId);
    }
}

