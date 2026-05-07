package com.example.loanservice.service;

import com.example.loanservice.domain.RejectionReason;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class EligibilityService {

    public List<RejectionReason> checkEligibility(
            int age,
            int tenureMonths,
            int creditScore,
            BigDecimal emi,
            BigDecimal monthlyIncome
    ) {

        List<RejectionReason> reasons = new ArrayList<>();

        if (creditScore < 600) {
            reasons.add(RejectionReason.LOW_CREDIT_SCORE);
        }

        int tenureYears = tenureMonths / 12;

        if ((age + tenureYears) > 65) {
            reasons.add(RejectionReason.AGE_TENURE_LIMIT_EXCEEDED);
        }

        BigDecimal sixtyPercentIncome =
                monthlyIncome.multiply(BigDecimal.valueOf(0.60));

        if (emi.compareTo(sixtyPercentIncome) > 0) {
            reasons.add(RejectionReason.EMI_EXCEEDS_60_PERCENT);
        }

        return reasons;
    }
}