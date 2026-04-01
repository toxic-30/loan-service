package com.toxic30.loan.service.impl;

import com.toxic30.loan.dto.LoanDTO;
import com.toxic30.loan.entity.Loan;
import com.toxic30.loan.exception.LoanAlreadyExistsException;
import com.toxic30.loan.exception.ResourceNotFoundException;
import com.toxic30.loan.mapper.LoanMapper;
import com.toxic30.loan.repository.LoanRepository;
import com.toxic30.loan.service.LoanService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class LoanServiceImpl implements LoanService
{
    private LoanRepository loanRepository;

    @Override
    public void createLoan(String mobileNumber) {
        Optional<Loan> optionalLoans= loanRepository.findByMobileNumber(mobileNumber);
        if(optionalLoans.isPresent()){
            throw new LoanAlreadyExistsException("Loan already registered with given mobileNumber "+mobileNumber);
        }
        loanRepository.save(createNewLoan(mobileNumber));
    }
    @Override
    public LoanDTO fetchLoanDetails(String mobileNumber) {
        Loan optLoan = loanRepository.findByMobileNumber(mobileNumber)
        .orElseThrow(()-> new ResourceNotFoundException("Loan","MobileNumber",mobileNumber));
        LoanDTO loanDTO = new LoanDTO();
        LoanMapper.mapLoanToLoanDto(optLoan,loanDTO);
        return loanDTO;
    }

    @Override
    public boolean updateAccount(LoanDTO loanDTO) {
        Loan loan = loanRepository.findByLoanNumber(loanDTO.getLoanNumber()).orElseThrow(
                () -> new ResourceNotFoundException("Loan", "LoanNumber", loanDTO.getLoanNumber()));
        LoanMapper.mapLoanToLoanDto(loan,loanDTO);
        loanRepository.save(loan);
        return true;
    }

    @Override
    public boolean deleteLoan(String mobileNumber) {
        Loan optLoan = loanRepository.findByMobileNumber(mobileNumber).orElseThrow(
                ()-> new ResourceNotFoundException("Loan","MobileNumber",mobileNumber));
        loanRepository.delete(optLoan);
        return true;
    }

    private Loan createNewLoan(String mobileNumber) {
        Loan newLoan = new Loan();
        long randomLoanNumber = 100000000000L + new Random().nextInt(900000000);
        newLoan.setLoanNumber(Long.toString(randomLoanNumber));
        newLoan.setMobileNumber(mobileNumber);
        newLoan.setLoanType("HOME LOAN");
        newLoan.setTotalLoan(100000);
        newLoan.setAmountPaid(0);
        newLoan.setOutstandingAmount(100000);
        return newLoan; }

}