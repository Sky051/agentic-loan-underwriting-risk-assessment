
package com.loanunderwriting.financial.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class DisposableIncomeService {

    public BigDecimal calculateDisposableIncome(
            BigDecimal monthlyIncome,
            BigDecimal monthlyExpenses,
            BigDecimal existingMonthlyDebt
    ) {

        if (monthlyIncome == null ||
                monthlyIncome.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Monthly income must be positive"
            );
        }

        if (monthlyExpenses == null ||
                monthlyExpenses.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Monthly expenses cannot be negative"
            );
        }

        if (existingMonthlyDebt == null ||
                existingMonthlyDebt.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Existing debt cannot be negative"
            );
        }

        return monthlyIncome
                .subtract(monthlyExpenses)
                .subtract(existingMonthlyDebt);
    }
}
