
package com.loanunderwriting.financial.dto;

import java.math.BigDecimal;

public record FinancialAssessmentResponse(
        BigDecimal monthlyIncome,
        BigDecimal monthlyExpenses,
        BigDecimal existingMonthlyDebt,
        BigDecimal requestedAmount,
        Integer tenureMonths,
        BigDecimal monthlyEmi,
        BigDecimal existingDti,
        BigDecimal postLoanDti,
        BigDecimal disposableIncome,
        BigDecimal disposableIncomeAfterEmi
) {}
