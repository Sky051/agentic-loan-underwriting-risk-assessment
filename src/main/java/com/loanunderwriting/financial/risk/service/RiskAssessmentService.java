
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

    public RiskAssessmentResponse assessRisk(
            FinancialAssessmentResponse assessment
    ) {

        int riskScore = 0;

        List<RiskFinding> findings = new ArrayList<>();

        BigDecimal postLoanDti = assessment.postLoanDti();
        BigDecimal existingDti = assessment.existingDti();
        BigDecimal disposableAfterEmi =
                assessment.disposableIncomeAfterEmi();

        // Rule 1: Evaluate post-loan DTI

        if (postLoanDti.compareTo(new BigDecimal("30")) > 0
                && postLoanDti.compareTo(new BigDecimal("40")) <= 0) {

            riskScore += 15;

            findings.add(new RiskFinding(
                    "MODERATE_POST_LOAN_DTI",
                    "POST_LOAN_DTI",
                    "Post-loan DTI is between 30% and 40%",
                    15
            ));

        } else if (postLoanDti.compareTo(new BigDecimal("40")) > 0
                && postLoanDti.compareTo(new BigDecimal("50")) <= 0) {

            riskScore += 30;

            findings.add(new RiskFinding(
                    "HIGH_POST_LOAN_DTI",
                    "POST_LOAN_DTI",
                    "Post-loan DTI is between 40% and 50%",
                    30
            ));

        } else if (postLoanDti.compareTo(new BigDecimal("50")) > 0) {

            riskScore += 40;

            findings.add(new RiskFinding(
                    "VERY_HIGH_POST_LOAN_DTI",
                    "POST_LOAN_DTI",
                    "Post-loan DTI exceeds 50%",
                    40
            ));
        }

        // Rule 2: Evaluate disposable income

        if (disposableAfterEmi.compareTo(BigDecimal.ZERO) <= 0) {

            riskScore += 40;

            findings.add(new RiskFinding(
                    "INSUFFICIENT_DISPOSABLE_INCOME",
                    "DISPOSABLE_INCOME_AFTER_EMI",
                    "Disposable income after proposed EMI is zero or negative",
                    40
            ));
        }

        // Rule 3: Evaluate existing DTI

        if (existingDti.compareTo(new BigDecimal("35")) > 0) {

            riskScore += 20;

            findings.add(new RiskFinding(
                    "HIGH_EXISTING_DTI",
                    "EXISTING_DTI",
                    "Existing DTI exceeds 35%",
                    20
            ));

        } else if (existingDti.compareTo(new BigDecimal("20")) > 0) {

            riskScore += 10;

            findings.add(new RiskFinding(
                    "MODERATE_EXISTING_DTI",
                    "EXISTING_DTI",
                    "Existing DTI is between 20% and 35%",
                    10
            ));
        }

        // Rule 4: Determine risk classification

        RiskLevel riskLevel;

        if (riskScore <= 20) {
            riskLevel = RiskLevel.LOW;
        } else if (riskScore <= 50) {
            riskLevel = RiskLevel.MEDIUM;
        } else {
            riskLevel = RiskLevel.HIGH;
        }

        return new RiskAssessmentResponse(
                riskScore,
                riskLevel,
                findings
        );
    }
}
