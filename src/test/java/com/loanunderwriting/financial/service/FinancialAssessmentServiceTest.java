
package com.loanunderwriting.financial.service;

import com.loanunderwriting.entity.LoanApplication;
import com.loanunderwriting.financial.dto.FinancialAssessmentResponse;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FinancialAssessmentServiceTest {

    private final FinancialAssessmentService service =
            new FinancialAssessmentService(
                    new EmiCalculatorService(),
                    new DtiCalculatorService(),
                    new DisposableIncomeService()
            );

    @Test
    void shouldCalculateCompleteFinancialAssessment() {

        LoanApplication application = createApplication(
                "85000",
                "25000",
                "10000",
                "500000",
                36
        );

        FinancialAssessmentResponse result =
                service.assess(application);

        assertEquals(
                new BigDecimal("16607.15"),
                result.monthlyEmi()
        );

        assertEquals(
                new BigDecimal("11.76"),
                result.existingDti()
        );

        assertEquals(
                new BigDecimal("31.30"),
                result.postLoanDti()
        );

        assertEquals(
                new BigDecimal("50000"),
                result.disposableIncome()
        );

        assertEquals(
                new BigDecimal("33392.85"),
                result.disposableIncomeAfterEmi()
        );
    }

    @Test
    void shouldIdentifyNegativeDisposableIncomeAfterEmi() {

        LoanApplication application = createApplication(
                "85000",
                "60000",
                "10000",
                "500000",
                36
        );

        FinancialAssessmentResponse result =
                service.assess(application);

        assertTrue(
                result.disposableIncomeAfterEmi()
                        .compareTo(BigDecimal.ZERO) < 0
        );
    }

    private LoanApplication createApplication(
            String income,
            String expenses,
            String existingDebt,
            String requestedAmount,
            int tenure
    ) {

        LoanApplication application = new LoanApplication();

        application.setApplicantName("Akash Shaw");
        application.setEmail("shaw@gmail.com");
        application.setMonthlyIncome(new BigDecimal(income));
        application.setMonthlyExpenses(new BigDecimal(expenses));
        application.setExistingMonthlyDebt(new BigDecimal(existingDebt));
        application.setRequestedAmount(new BigDecimal(requestedAmount));
        application.setLoanTenureMonths(tenure);

        return application;
    }
}
