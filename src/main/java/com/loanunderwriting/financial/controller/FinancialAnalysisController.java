
package com.loanunderwriting.financial.controller;

import com.loanunderwriting.entity.LoanApplication;
import com.loanunderwriting.repository.LoanApplicationRepository;

import com.loanunderwriting.financial.dto.EmiCalculationRequest;
import com.loanunderwriting.financial.dto.EmiCalculationResponse;
import com.loanunderwriting.financial.dto.FinancialAssessmentResponse;

import com.loanunderwriting.financial.service.EmiCalculatorService;
import com.loanunderwriting.financial.service.FinancialAssessmentService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/financial-analysis")
public class FinancialAnalysisController {

    private final EmiCalculatorService emiCalculatorService;
    private final FinancialAssessmentService financialAssessmentService;
    private final LoanApplicationRepository loanApplicationRepository;

    public FinancialAnalysisController(
            EmiCalculatorService emiCalculatorService,
            FinancialAssessmentService financialAssessmentService,
            LoanApplicationRepository loanApplicationRepository
    ) {
        this.emiCalculatorService = emiCalculatorService;
        this.financialAssessmentService = financialAssessmentService;
        this.loanApplicationRepository = loanApplicationRepository;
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
    public ResponseEntity<FinancialAssessmentResponse> assessApplication(
            @PathVariable UUID applicationId
    ) {

        LoanApplication application = loanApplicationRepository
                .findById(applicationId)
                .orElseThrow(() -> new RuntimeException(
                        "Loan application not found"
                ));

        FinancialAssessmentResponse response =
                financialAssessmentService.assess(application);

        return ResponseEntity.ok(response);
    }
}
