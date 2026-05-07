package com.example.loanservice.util;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

public class EmiCalculator {

    private static final BigDecimal MONTHS_IN_YEAR = BigDecimal.valueOf(12);

    public static BigDecimal calculateEmi(
            BigDecimal principal,
            BigDecimal annualInterestRate,
            int tenureMonths
    ) {

        BigDecimal monthlyRate = annualInterestRate
                .divide(BigDecimal.valueOf(100), 10, RoundingMode.HALF_UP)
                .divide(MONTHS_IN_YEAR, 10, RoundingMode.HALF_UP);

        BigDecimal onePlusR = BigDecimal.ONE.add(monthlyRate);

        BigDecimal power = onePlusR.pow(tenureMonths, MathContext.DECIMAL64);

        BigDecimal numerator = principal
                .multiply(monthlyRate)
                .multiply(power);

        BigDecimal denominator = power.subtract(BigDecimal.ONE);

        return numerator
                .divide(denominator, 2, RoundingMode.HALF_UP);
    }
}