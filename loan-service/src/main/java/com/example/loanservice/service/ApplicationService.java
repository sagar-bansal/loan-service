package com.example.loanservice.service;

import com.example.loanservice.domain.*;
import com.example.loanservice.dto.LoanApplicationRequest;
import com.example.loanservice.util.EmiCalculator;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.UUID;

@Service
public class ApplicationService {

    private final RiskService riskService;
    private final EligibilityService eligibilityService;
    private final InterestService interestService;

    public ApplicationService(
            RiskService riskService,
            EligibilityService eligibilityService,
            InterestService interestService
    ) {
        this.riskService = riskService;
        this.eligibilityService = eligibilityService;
        this.interestService = interestService;
    }

    public Application processApplication(LoanApplicationRequest request) {

        LoanApplicationRequest.ApplicantDTO applicant =
                request.getApplicant();

        LoanApplicationRequest.LoanDTO loan =
                request.getLoan();

        RiskBand riskBand =
                riskService.classifyRisk(applicant.getCreditScore());

        BigDecimal interestRate =
                interestService.calculateInterestRate(
                        riskBand,
                        applicant.getEmploymentType(),
                        loan.getAmount()
                );

        BigDecimal emi =
                EmiCalculator.calculateEmi(
                        loan.getAmount(),
                        interestRate,
                        loan.getTenureMonths()
                );

        List<RejectionReason> rejectionReasons =
                eligibilityService.checkEligibility(
                        applicant.getAge(),
                        loan.getTenureMonths(),
                        applicant.getCreditScore(),
                        emi,
                        applicant.getMonthlyIncome()
                );

        BigDecimal fiftyPercentIncome =
                applicant.getMonthlyIncome()
                        .multiply(new BigDecimal("0.50"));

        if (emi.compareTo(fiftyPercentIncome) > 0) {
            rejectionReasons.add(
                    RejectionReason.EMI_EXCEEDS_50_PERCENT
            );
        }

        Application application = new Application();

        application.setApplicationId(UUID.randomUUID());

        if (!rejectionReasons.isEmpty()) {

            application.setStatus(ApplicationStatus.REJECTED);
            application.setRejectionReasons(rejectionReasons);

            return application;
        }

        Offer offer = new Offer();

        offer.setInterestRate(
                interestRate.setScale(2, RoundingMode.HALF_UP)
        );

        offer.setTenureMonths(
                loan.getTenureMonths()
        );

        offer.setEmi(
                emi.setScale(2, RoundingMode.HALF_UP)
        );

        BigDecimal totalPayable =
                emi.multiply(
                        BigDecimal.valueOf(
                                loan.getTenureMonths()
                        )
                );

        offer.setTotalPayable(
                totalPayable.setScale(2, RoundingMode.HALF_UP)
        );

        application.setStatus(ApplicationStatus.APPROVED);
        application.setRiskBand(riskBand);
        application.setOffer(offer);

        return application;
    }
}