
package com.loanunderwriting.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record LoanApplicationRequest(

        @NotBlank
        String applicantName,

        @NotBlank
        @Email
        String email,

        @NotNull
        @DecimalMin("0.01")
        BigDecimal monthlyIncome,

        @NotNull
        @DecimalMin("0.00")
        BigDecimal monthlyExpenses,

        @NotNull
        @DecimalMin("0.00")
        BigDecimal existingMonthlyDebt,

        @NotNull
        @DecimalMin("1.00")
        BigDecimal requestedAmount,

        @NotNull
        @Min(1)
        @Max(360)
        Integer loanTenureMonths

) {}
