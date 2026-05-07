package com.example.loanservice.controller;

import com.example.loanservice.dto.LoanApplicationRequest;
import com.example.loanservice.service.ApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(
            ApplicationService applicationService
    ) {
        this.applicationService = applicationService;
    }

    @PostMapping
    public ResponseEntity<?> createApplication(
            @Valid @RequestBody LoanApplicationRequest request
    ) {

        return ResponseEntity.ok(
                applicationService.processApplication(request)
        );
    }
}