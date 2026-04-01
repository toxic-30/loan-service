package com.toxic30.loan.service;

import com.toxic30.loan.dto.LoanDTO;

public interface LoanService {
    void createLoan(String mobileNumber);
    LoanDTO fetchLoanDetails(String mobileNumber);
    boolean updateAccount(LoanDTO loanDTO);
    boolean deleteLoan(String mobileNumber);
}