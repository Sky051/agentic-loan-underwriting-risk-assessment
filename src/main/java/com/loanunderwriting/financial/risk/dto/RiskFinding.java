
package com.loanunderwriting.financial.risk.dto;

public record RiskFinding(
        String code,
        String metric,
        String description,
        int riskPoints
) {}

