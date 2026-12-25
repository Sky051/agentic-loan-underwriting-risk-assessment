
package com.loanunderwriting.financial.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

@Service
public class EmiCalculatorService {

    private static final BigDecimal ANNUAL_INTEREST_RATE =
            new BigDecimal("12");

    private static final MathContext MC =
            new MathContext(20, RoundingMode.HALF_UP);

    public BigDecimal calculateEmi(
            BigDecimal principal,
            int tenureMonths
    ) {

        if (principal == null ||
                principal.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Principal must be positive");
        }

        if (tenureMonths <= 0) {
            throw new IllegalArgumentException("Tenure must be positive");
        }

        BigDecimal monthlyRate = ANNUAL_INTEREST_RATE
                .divide(new BigDecimal("1200"), MC);

        BigDecimal onePlusRate = BigDecimal.ONE.add(monthlyRate, MC);

        BigDecimal powerValue = onePlusRate.pow(tenureMonths, MC);

        BigDecimal numerator = principal
                .multiply(monthlyRate, MC)
                .multiply(powerValue, MC);

        BigDecimal denominator = powerValue.subtract(BigDecimal.ONE, MC);

        return numerator.divide(
                denominator,
                2,
                RoundingMode.HALF_UP
        );
    }
}
