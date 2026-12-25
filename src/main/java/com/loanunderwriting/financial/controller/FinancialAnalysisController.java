
package com.loanunderwriting.financial.controller;

import com.loanunderwriting.entity.LoanApplication;
import com.loanunderwriting.repository.LoanApplicationRepository;

import com.loanunderwriting.financial.dto.EmiCalculationRequest;
import com.loanunderwriting.financial.dto.EmiCalculationResponse;
import com.loanunderwriting.financial.dto.FinancialAssessmentResponse;

import com.loanunderwriting.financial.service.EmiCalculatorService;
import com.loanunderwriting.financial.service.FinancialAssessmentService;

import com.loanunderwriting.financial.dto.CompleteLoanAssessmentResponse;
import com.loanunderwriting.financial.risk.service.RiskAssessmentService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.loanunderwriting.financial.risk.dto.RiskAssessmentResponse;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/financial-analysis")
public class FinancialAnalysisController {

    private final EmiCalculatorService emiCalculatorService;
    private final FinancialAssessmentService financialAssessmentService;
    private final LoanApplicationRepository loanApplicationRepository;
    private final RiskAssessmentService riskAssessmentService;

    public FinancialAnalysisController(
            EmiCalculatorService emiCalculatorService,
            FinancialAssessmentService financialAssessmentService,
            LoanApplicationRepository loanApplicationRepository,
            RiskAssessmentService riskAssessmentService
    ) {
        this.emiCalculatorService = emiCalculatorService;
        this.financialAssessmentService = financialAssessmentService;
        this.loanApplicationRepository = loanApplicationRepository;
        this.riskAssessmentService=riskAssessmentService;
    }

    @PostMapping("/emi")
    public ResponseEntity<EmiCalculationResponse> calculateEmi(
            @Valid @RequestBody EmiCalculationRequest request
    ) {

        BigDecimal emi = emiCalculatorService.calculateEmi(
                request.principal(),
                request.tenureMonths()
        );

        BigDecimal totalPayment = emi.multiply(
                BigDecimal.valueOf(request.tenureMonths())
        ).setScale(2, RoundingMode.HALF_UP);

        BigDecimal totalInterest = totalPayment.subtract(
                request.principal()
        ).setScale(2, RoundingMode.HALF_UP);

        EmiCalculationResponse response = new EmiCalculationResponse(
                request.principal(),
                new BigDecimal("12.00"),
                request.tenureMonths(),
                emi,
                totalPayment,
                totalInterest
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/applications/{applicationId}")
    public ResponseEntity<CompleteLoanAssessmentResponse> getCompleteAssessment(
            @PathVariable UUID applicationId
    ) {

        LoanApplication application = loanApplicationRepository
                .findById(applicationId)
                .orElseThrow(() ->
                        new RuntimeException("Loan application not found")
                );

        // Step 1: Calculate financial metrics
        FinancialAssessmentResponse financialAssessment =
                financialAssessmentService.assess(application);

        // Step 2: Calculate risk using financial metrics
        RiskAssessmentResponse riskAssessment =
                riskAssessmentService.assess(financialAssessment);

        // Step 3: Combine both results
        CompleteLoanAssessmentResponse response =
                new CompleteLoanAssessmentResponse(
                        financialAssessment,
                        riskAssessment
                );

        return ResponseEntity.ok(response);
    }
}
