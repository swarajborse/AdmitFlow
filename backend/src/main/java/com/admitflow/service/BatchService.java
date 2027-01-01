
package com.admitflow.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.admitflow.entity.Batch;
import com.admitflow.repository.BatchRepository;

@Service
public class BatchService {

    private final BatchRepository batchRepository;

    public BatchService(BatchRepository batchRepository) {
        this.batchRepository = batchRepository;
    }

    public List<Batch> getAllBatches(Long institutionId) {
        return batchRepository.findAllByInstitutionId(institutionId);
    }

    public Batch getBatch(Long batchId, Long institutionId) {
        return batchRepository
                .findByIdAndInstitutionId(batchId, institutionId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Batch not found"));
    }
}

