
package com.loanunderwriting.financial.risk.dto;

import com.loanunderwriting.financial.risk.enums.RiskLevel;

import java.util.List;

public record RiskAssessmentResponse(
        int riskScore,
        RiskLevel riskLevel,
        List<RiskFinding> findings
) {}
