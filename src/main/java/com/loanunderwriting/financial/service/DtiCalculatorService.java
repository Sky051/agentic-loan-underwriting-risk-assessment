
package com.loanunderwriting.financial.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class DtiCalculatorService {

    public BigDecimal calculateDti(
            BigDecimal monthlyIncome,
            BigDecimal existingMonthlyDebt
    ) {

        if (monthlyIncome == null ||
                monthlyIncome.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Monthly income must be positive"
            );
        }

        if (existingMonthlyDebt == null ||
                existingMonthlyDebt.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Existing debt cannot be negative"
            );
        }

        return existingMonthlyDebt
                .multiply(new BigDecimal("100"))
                .divide(monthlyIncome, 2, RoundingMode.HALF_UP);
    }
}
