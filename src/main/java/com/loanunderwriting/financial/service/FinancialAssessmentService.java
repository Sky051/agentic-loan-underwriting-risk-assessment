
package com.loanunderwriting.financial.service;

import com.loanunderwriting.financial.dto.FinancialAssessmentResponse;
import com.loanunderwriting.entity.LoanApplication;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class FinancialAssessmentService {

    private final EmiCalculatorService emiCalculatorService;
    private final DtiCalculatorService dtiCalculatorService;
    private final DisposableIncomeService disposableIncomeService;

    public FinancialAssessmentService(
            EmiCalculatorService emiCalculatorService,
            DtiCalculatorService dtiCalculatorService,
            DisposableIncomeService disposableIncomeService
    ) {
        this.emiCalculatorService = emiCalculatorService;
        this.dtiCalculatorService = dtiCalculatorService;
        this.disposableIncomeService = disposableIncomeService;
    }

    public FinancialAssessmentResponse assess(
            LoanApplication application
    ) {

        BigDecimal income = application.getMonthlyIncome();
        BigDecimal expenses = application.getMonthlyExpenses();
        BigDecimal existingDebt = application.getExistingMonthlyDebt();
        BigDecimal requestedAmount = application.getRequestedAmount();
        Integer tenure = application.getLoanTenureMonths();

        BigDecimal emi = emiCalculatorService.calculateEmi(
                requestedAmount,
                tenure
        );

        BigDecimal existingDti = dtiCalculatorService.calculateDti(
                income,
                existingDebt
        );

        BigDecimal postLoanDti = dtiCalculatorService.calculateDti(
                income,
                existingDebt.add(emi)
        );

        BigDecimal disposableIncome =
                disposableIncomeService.calculateDisposableIncome(
                        income,
                        expenses,
                        existingDebt
                );

        BigDecimal disposableAfterEmi =
                disposableIncome.subtract(emi);

        return new FinancialAssessmentResponse(
                income,
                expenses,
                existingDebt,
                requestedAmount,
                tenure,
                emi,
                existingDti,
                postLoanDti,
                disposableIncome,
                disposableAfterEmi
        );
    }
}
