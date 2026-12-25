
package com.loanunderwriting.financial.dto;

import java.math.BigDecimal;

public record EmiCalculationResponse(
        BigDecimal principal,
        BigDecimal annualInterestRate,
        Integer tenureMonths,
        BigDecimal monthlyEmi,
        BigDecimal totalPayment,
        BigDecimal totalInterest
) {}
