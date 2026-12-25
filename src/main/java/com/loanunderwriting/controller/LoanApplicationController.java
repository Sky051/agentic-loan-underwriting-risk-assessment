
package com.loanunderwriting.controller;

import com.loanunderwriting.dto.LoanApplicationRequest;
import com.loanunderwriting.dto.LoanApplicationResponse;
import com.loanunderwriting.service.LoanApplicationService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/loan-applications")
public class LoanApplicationController {

    private final LoanApplicationService service;

    public LoanApplicationController(LoanApplicationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<LoanApplicationResponse> createApplication(
            @Valid @RequestBody LoanApplicationRequest request) {

        LoanApplicationResponse response =
                service.createApplication(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<LoanApplicationResponse>> getAllApplications() {

        return ResponseEntity.ok(service.getAllApplications());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoanApplicationResponse> getApplicationById(
            @PathVariable UUID id) {

        return ResponseEntity.ok(service.getApplicationById(id));
    }
}
