
package com.loanunderwriting.service;

import com.loanunderwriting.dto.LoanApplicationRequest;
import com.loanunderwriting.dto.LoanApplicationResponse;
import com.loanunderwriting.entity.LoanApplication;
import com.loanunderwriting.repository.LoanApplicationRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class LoanApplicationService {

    private final LoanApplicationRepository repository;

    public LoanApplicationService(LoanApplicationRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public LoanApplicationResponse createApplication(
            LoanApplicationRequest request) {

        LoanApplication application = new LoanApplication();

        application.setApplicantName(request.applicantName());
        application.setEmail(request.email());
        application.setMonthlyIncome(request.monthlyIncome());
        application.setMonthlyExpenses(request.monthlyExpenses());
        application.setExistingMonthlyDebt(
                request.existingMonthlyDebt());
        application.setRequestedAmount(request.requestedAmount());
        application.setLoanTenureMonths(request.loanTenureMonths());

        LoanApplication saved = repository.save(application);

        return mapToResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<LoanApplicationResponse> getAllApplications() {

        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public LoanApplicationResponse getApplicationById(UUID id) {

        LoanApplication application = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Loan application not found"));

        return mapToResponse(application);
    }

    private LoanApplicationResponse mapToResponse(
            LoanApplication application) {

        return new LoanApplicationResponse(
                application.getId(),
                application.getApplicantName(),
                application.getEmail(),
                application.getMonthlyIncome(),
                application.getMonthlyExpenses(),
                application.getExistingMonthlyDebt(),
                application.getRequestedAmount(),
                application.getLoanTenureMonths(),
                application.getStatus(),
                application.getCreatedAt()
        );
    }
}
