
package com.loanunderwriting.financial.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record EmiCalculationRequest(

        @NotNull
        @DecimalMin("0.01")
        BigDecimal principal,

        @NotNull
        @Min(1)
        @Max(360)
        Integer tenureMonths

) {}
