
package com.loanunderwriting.repository;

import com.loanunderwriting.entity.LoanApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LoanApplicationRepository
        extends JpaRepository<LoanApplication, UUID> {

}
