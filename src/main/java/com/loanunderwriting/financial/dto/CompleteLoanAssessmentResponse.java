
package com.loanunderwriting.financial.dto;

import com.loanunderwriting.financial.risk.dto.RiskAssessmentResponse;

public record CompleteLoanAssessmentResponse(
        FinancialAssessmentResponse financialAssessment,
        RiskAssessmentResponse riskAssessment
) {}
