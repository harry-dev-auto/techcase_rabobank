
package nl.rabobank.testcase.backend.controller;

import nl.rabobank.testcase.backend.dto.LoanRequest;
import nl.rabobank.testcase.backend.dto.LoanResponse;
import nl.rabobank.testcase.backend.service.LoanService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loans")
@CrossOrigin(origins = "http://localhost:4200")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping("/calculate-emi")
    public ResponseEntity<?> calculateEmi(
            @Valid @RequestBody LoanRequest request) {
                
        LoanResponse response = loanService.calculateEmi(request);

        return ResponseEntity.ok(response);
    }
}
