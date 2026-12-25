
package com.loanunderwriting.financial.service;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DtiCalculatorServiceTest {

    private final DtiCalculatorService service =
            new DtiCalculatorService();

    @Test
    void shouldCalculateDtiCorrectly() {

        BigDecimal result = service.calculateDti(
                new BigDecimal("85000"),
                new BigDecimal("10000")
        );

        assertEquals(new BigDecimal("11.76"), result);
    }
}
