package com.example.loanservice.domain;

import java.util.List;
import java.util.UUID;

public class Application {
    private UUID applicationId;
    private ApplicationStatus status;
    private RiskBand riskBand;
    private List<RejectionReason> rejectionReasons;
    private Offer offer;

    // getters & setters
}