package com.example.loanservice.service;

import com.example.loanservice.domain.EmploymentType;
import com.example.loanservice.domain.RiskBand;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class InterestService {

    private static final BigDecimal BASE_RATE = BigDecimal.valueOf(12);

    public BigDecimal calculateInterestRate(
            RiskBand riskBand,
            EmploymentType employmentType,
            BigDecimal loanAmount
    ) {

        BigDecimal finalRate = BASE_RATE;

        // Risk Premium
        switch (riskBand) {
            case MEDIUM -> finalRate = finalRate.add(BigDecimal.valueOf(1.5));
            case HIGH -> finalRate = finalRate.add(BigDecimal.valueOf(3));
            default -> {
            }
        }

        // Employment Premium
        if (employmentType == EmploymentType.SELF_EMPLOYED) {
            finalRate = finalRate.add(BigDecimal.valueOf(1));
        }

        // Loan Size Premium
        if (loanAmount.compareTo(BigDecimal.valueOf(1000000)) > 0) {
            finalRate = finalRate.add(BigDecimal.valueOf(0.5));
        }

        return finalRate;
    }
}