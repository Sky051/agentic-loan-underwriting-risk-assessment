
package com.loanunderwriting.financial.risk.service;

import com.loanunderwriting.financial.dto.FinancialAssessmentResponse;
import com.loanunderwriting.financial.risk.dto.RiskAssessmentResponse;
import com.loanunderwriting.financial.risk.enums.RiskLevel;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class RiskAssessmentServiceTest {

    private final RiskAssessmentService service =
            new RiskAssessmentService();

    private FinancialAssessmentResponse createAssessment(
            String existingDti,
            String postLoanDti,
            String disposableAfterEmi
    ) {
        return new FinancialAssessmentResponse(
                new BigDecimal("85000"),
                new BigDecimal("25000"),
                new BigDecimal("10000"),
                new BigDecimal("500000"),
                36,
                new BigDecimal("16607.15"),
                new BigDecimal(existingDti),
                new BigDecimal(postLoanDti),
                new BigDecimal("50000"),
                new BigDecimal(disposableAfterEmi)
        );
    }

    @Test
    void shouldClassifyLowRiskApplicant() {

        FinancialAssessmentResponse assessment =
                createAssessment("11.76", "31.30", "33392.85");

        RiskAssessmentResponse result = service.assess(assessment);

        assertEquals(15, result.riskScore());
        assertEquals(RiskLevel.LOW, result.riskLevel());
        assertEquals(1, result.findings().size());
    }

    @Test
    void shouldClassifyMediumRiskApplicant() {

        FinancialAssessmentResponse assessment =
                createAssessment("25.00", "42.00", "20000");

        RiskAssessmentResponse result = service.assess(assessment);

        assertEquals(40, result.riskScore());
        assertEquals(RiskLevel.MEDIUM, result.riskLevel());
    }

    @Test
    void shouldClassifyHighRiskApplicant() {

        FinancialAssessmentResponse assessment =
                createAssessment("40.00", "55.00", "-5000");

        RiskAssessmentResponse result = service.assess(assessment);

        assertEquals(100, result.riskScore());
        assertEquals(RiskLevel.HIGH, result.riskLevel());
    }
}
