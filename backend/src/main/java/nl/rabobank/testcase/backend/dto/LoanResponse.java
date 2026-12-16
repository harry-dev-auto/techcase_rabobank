package nl.rabobank.testcase.backend.dto;

import java.math.BigDecimal;

public record LoanResponse(
    BigDecimal emiAmount
) {}