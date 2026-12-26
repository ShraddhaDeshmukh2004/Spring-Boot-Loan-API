
package com.jsp.controller;

import java.net.URI;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jsp.dto.LoanDto;
import com.jsp.dto.LoanRequest;
import com.jsp.service.LoanService;

@RestController
public class LoanController {

    private final com.jsp.service.LoanService loanService;

    // Constructor injection
    public LoanController(com.jsp.service.LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping("/loans")
    public ResponseEntity<LoanDto> createLoan(
            @Valid @RequestBody LoanRequest request) {

        LoanDto loan = loanService.create(
            request.memberId(),
            request.bookId()
        );

        URI location = URI.create("/loans/" + loan.id());

        return ResponseEntity
                .created(location)
                .body(loan);
    }
}
