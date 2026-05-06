package com.example.loanservice.dto;

import com.example.loanservice.domain.EmploymentType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.jetbrains.annotations.NotNull;

import java.math.BigDecimal;

public class LoanApplicationRequest {

    @Valid
    @NotNull
    private ApplicantDTO applicant;

    @Valid
    @NotNull
    private LoanDTO loan;

    // getters & setters

    public static class ApplicantDTO {

        @NotBlank
        private String name;

        @Min(21)
        @Max(60)
        private int age;

        @NotNull
        @DecimalMin(value = "0.0", inclusive = false)
        private BigDecimal monthlyIncome;

        @NotNull
        private EmploymentType employmentType;

        @Min(300)
        @Max(900)
        private int creditScore;

        // getters & setters
    }

    public static class LoanDTO {

        @NotNull
        @DecimalMin(value = "10000")
        @DecimalMax(value = "5000000")
        private BigDecimal amount;

        @Min(6)
        @Max(360)
        private int tenureMonths;

        @NotBlank
        private String purpose;

        // getters & setters
    }
}