
package nl.rabobank.testcase.backend.service;

import nl.rabobank.testcase.backend.dto.LoanRequest;
import nl.rabobank.testcase.backend.dto.LoanResponse;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

@Service
public class LoanService {

    private static final MathContext MC = MathContext.DECIMAL128;

    public LoanResponse calculateEmi(LoanRequest loanRequest) {
        BigDecimal emiAmount;
        BigDecimal loan = loanRequest.loan();
        BigDecimal monthlyInterestRate =
                loanRequest.yearlyInterestRate()
                        .divide(BigDecimal.valueOf(1200), MC);

        int numberOfPayments = loanRequest.loanTermInYears() * 12;

        if (monthlyInterestRate.compareTo(BigDecimal.ZERO) == 0) {
            emiAmount = loan.divide(
                BigDecimal.valueOf(numberOfPayments),
                2,
                RoundingMode.HALF_UP
            );
        } else {
            BigDecimal factor = BigDecimal.ONE
                .add(monthlyInterestRate)
                .pow(numberOfPayments, MC);

            BigDecimal numerator = loan
                .multiply(monthlyInterestRate, MC)
                .multiply(factor, MC);

            BigDecimal denominator = factor.subtract(BigDecimal.ONE);

            emiAmount = numerator.divide(
                denominator,
                2,
                RoundingMode.HALF_UP
            );
        }

        return new LoanResponse(emiAmount);
    }
}
