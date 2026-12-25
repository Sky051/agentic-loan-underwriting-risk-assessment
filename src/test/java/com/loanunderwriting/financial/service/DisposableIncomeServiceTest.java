
package com.loanunderwriting.financial.service;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DisposableIncomeServiceTest {

    private final DisposableIncomeService service =
            new DisposableIncomeService();

    @Test
    void shouldCalculateDisposableIncomeCorrectly() {

        BigDecimal result = service.calculateDisposableIncome(
                new BigDecimal("85000"),
                new BigDecimal("25000"),
                new BigDecimal("10000")
        );

        assertEquals(new BigDecimal("50000"), result);
    }
}
