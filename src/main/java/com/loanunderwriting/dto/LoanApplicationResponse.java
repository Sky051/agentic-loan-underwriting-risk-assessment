
package com.loanunderwriting.dto;

import com.loanunderwriting.enums.ApplicationStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record LoanApplicationResponse(
        UUID id,
        String applicantName,
        String email,
        BigDecimal monthlyIncome,
        BigDecimal monthlyExpenses,
        BigDecimal existingMonthlyDebt,
        BigDecimal requestedAmount,
        Integer loanTenureMonths,
        ApplicationStatus status,
        LocalDateTime createdAt
) {}
