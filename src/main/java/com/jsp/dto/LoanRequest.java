package com.jsp.dto;

import jakarta.validation.constraints.Positive;

public record LoanRequest(

    @Positive(message = "Member ID must be positive")
    long memberId,

    @Positive(message = "Book ID must be positive")
    long bookId

) {}
