
package com.loanunderwriting.financial.service;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class EmiCalculatorServiceTest {

    private final EmiCalculatorService emiCalculator =
            new EmiCalculatorService();

    @Test
    void shouldCalculateEmiCorrectly() {

        BigDecimal principal = new BigDecimal("500000");

        BigDecimal emi = emiCalculator.calculateEmi(
                principal,
                36
        );

        assertEquals(
                new BigDecimal("16607.15"),
                emi
        );
    }

    @Test
    void shouldRejectZeroPrincipal() {

        assertThrows(
                IllegalArgumentException.class,
                () -> emiCalculator.calculateEmi(
                        BigDecimal.ZERO,
                        36
                )
        );
    }

    @Test
    void shouldRejectInvalidTenure() {

        assertThrows(
                IllegalArgumentException.class,
                () -> emiCalculator.calculateEmi(
                        new BigDecimal("500000"),
                        0
                )
        );
    }
}
