package com.jsp.service;

import org.springframework.stereotype.Service;

import com.jsp.dto.LoanDto;

@Service
public interface LoanService {

    LoanDto create(long memberId, long bookId);

}
