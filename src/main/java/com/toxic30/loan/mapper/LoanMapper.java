package com.toxic30.loan.mapper;

import com.toxic30.loan.dto.LoanDTO;
import com.toxic30.loan.entity.Loan;

public class LoanMapper {

    public static LoanDTO mapLoanToLoanDto(Loan loan, LoanDTO loanDto){
       loanDto.setLoanNumber(loan.getLoanNumber());
       loanDto.setLoanType(loan.getLoanType());
       loanDto.setTotalLoan(loan.getTotalLoan());
       loanDto.setAmountPaid(loan.getAmountPaid());
       loanDto.setMobileNumber(loan.getMobileNumber());
       loanDto.setOutstandingAmount(loan.getOutstandingAmount());
        return loanDto;
    }
    public static Loan mapLoanDtoToLoan(Loan loan, LoanDTO loanDto){
        loan.setLoanNumber(loanDto.getLoanNumber());
        loan.setLoanType(loanDto.getLoanType());
        loan.setTotalLoan(loanDto.getTotalLoan());
        loan.setAmountPaid(loanDto.getAmountPaid());
        loan.setMobileNumber(loanDto.getMobileNumber());
        loan.setOutstandingAmount(loanDto.getOutstandingAmount());
        return loan;
    }
}
