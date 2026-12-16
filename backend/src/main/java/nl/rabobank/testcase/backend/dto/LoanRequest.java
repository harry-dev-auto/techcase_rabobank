package nl.rabobank.testcase.backend.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record LoanRequest(

    @NotNull(message = "Leenbedrag is verplicht")
    @DecimalMin(value = "0", inclusive = false, message = "Leenbedrag moet groter zijn dan 0")
    BigDecimal loan,

    @NotNull(message = "Jaarlijke rente is verplicht")
    @DecimalMin(value = "0", inclusive = false, message = "Jaarlijke rente moet groter zijn dan 0")
    @DecimalMax(value = "100", message = "Jaarlijke rente kan niet hoger dan 100 zijn")
    BigDecimal yearlyInterestRate,

    @NotNull(message = "Looptijd in jaren is verplicht")
    @Min(value = 0, message = "Looptijd in jaren moet groter zijn dan 0")
    @Max(value = 30, message = "Looptijd in jaren kan niet hoger dan 30 zijn")
    Integer loanTermInYears

) {}

