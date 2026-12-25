
package com.loanunderwriting.financial.risk.service;

import com.loanunderwriting.financial.dto.FinancialAssessmentResponse;
import com.loanunderwriting.financial.risk.dto.RiskAssessmentResponse;
import com.loanunderwriting.financial.risk.dto.RiskFinding;
import com.loanunderwriting.financial.risk.enums.RiskLevel;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class RiskAssessmentService {

    public RiskAssessmentResponse assess(
            FinancialAssessmentResponse assessment
    ) {

        int riskScore = 0;

        List<RiskFinding> findings = new ArrayList<>();

        BigDecimal postLoanDti = assessment.postLoanDti();
        BigDecimal existingDti = assessment.existingDti();
        BigDecimal disposableIncomeAfterEmi =
                assessment.disposableIncomeAfterEmi();

        // Rule 1: Post-loan DTI
        if (postLoanDti.compareTo(new BigDecimal("30")) <= 0) {

            // No additional risk points
        }
        else if (postLoanDti.compareTo(new BigDecimal("40")) <= 0) {

            riskScore += 15;

            findings.add(new RiskFinding(
                    "MODERATE_POST_LOAN_DTI",
                    "Post-loan DTI",
                    "Post-loan debt-to-income ratio is moderately high.",
                    15
            ));
        }
        else if (postLoanDti.compareTo(new BigDecimal("50")) <= 0) {

            riskScore += 30;

            findings.add(new RiskFinding(
                    "HIGH_POST_LOAN_DTI",
                    "Post-loan DTI",
                    "Post-loan debt-to-income ratio is high.",
                    30
            ));
        }
        else {

            riskScore += 40;

            findings.add(new RiskFinding(
                    "VERY_HIGH_POST_LOAN_DTI",
                    "Post-loan DTI",
                    "Post-loan debt-to-income ratio exceeds 50%.",
                    40
            ));
        }

        // Rule 2: Existing DTI
        if (existingDti.compareTo(new BigDecimal("20")) <= 0) {

            // No additional risk points
        }
        else if (existingDti.compareTo(new BigDecimal("35")) <= 0) {

            riskScore += 10;

            findings.add(new RiskFinding(
                    "MODERATE_EXISTING_DTI",
                    "Existing DTI",
                    "Applicant already has a moderate debt burden.",
                    10
            ));
        }
        else {

            riskScore += 20;

            findings.add(new RiskFinding(
                    "HIGH_EXISTING_DTI",
                    "Existing DTI",
                    "Applicant already has a high debt burden.",
                    20
            ));
        }

        // Rule 3: Disposable income after EMI
        if (disposableIncomeAfterEmi.compareTo(BigDecimal.ZERO) <= 0) {

            riskScore += 40;

            findings.add(new RiskFinding(
                    "INSUFFICIENT_DISPOSABLE_INCOME",
                    "Disposable income",
                    "Applicant has no positive disposable income after EMI.",
                    40
            ));
        }

        // Final risk classification
        RiskLevel riskLevel;

        if (riskScore <= 20) {
            riskLevel = RiskLevel.LOW;
        }
        else if (riskScore <= 50) {
            riskLevel = RiskLevel.MEDIUM;
        }
        else {
            riskLevel = RiskLevel.HIGH;
        }

        return new RiskAssessmentResponse(
                riskScore,
                riskLevel,
                findings
        );
    }
}
