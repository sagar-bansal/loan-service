package com.example.loanservice.controller;

import com.example.loanservice.dto.LoanApplicationRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    @PostMapping
    public ResponseEntity<?> createApplication(
            @Valid @RequestBody LoanApplicationRequest request
    ) {

        return ResponseEntity.ok(
                Map.of(
                        "applicationId", UUID.randomUUID(),
                        "status", "RECEIVED"
                )
        );
    }
}