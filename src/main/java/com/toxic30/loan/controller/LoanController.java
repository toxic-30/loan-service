package com.toxic30.loan.controller;

import com.toxic30.loan.dto.ErrorResponseDTO;
import com.toxic30.loan.dto.LoanDTO;
import com.toxic30.loan.dto.ResponseDTO;
import com.toxic30.loan.service.LoanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loan")
@AllArgsConstructor
public class LoanController {

    private LoanService loanService;

    @Operation( summary = "Create Loan REST API",
            description = "REST API to create loan service inside EazyBank")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "HTTP Status CREATED"),
            @ApiResponse(responseCode = "500", description = "HTTP Status Internal Server Error",
            content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class)))
    })
    @PostMapping("/create")
    public ResponseEntity<ResponseDTO> createLoan(@RequestParam
                          @Pattern(regexp="(^$|[0-9]{10})",message = "Mobile number must be 10 digits")
                          String mobileNumber) {
        loanService.createLoan(mobileNumber);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseDTO("201", "Loan record created successfully"));
    }

    @Operation(summary = "Fetch Loan Details REST API",
            description = "REST API to fetch loan details based on a mobile number"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "HTTP Status OK"),
            @ApiResponse(responseCode = "500", description = "HTTP Status Internal Server Error",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
            )
    })
    @GetMapping("/fetch")
    public ResponseEntity<LoanDTO> fetchLoanDetails(@RequestParam
           @Pattern(regexp = "(^$|[0-9]{10})", message = "Phone number must be 10 digit")
           String mobileNumber) {
        LoanDTO customerDTO = loanService.fetchLoanDetails(mobileNumber);
        return ResponseEntity.status(HttpStatus.OK).body(customerDTO);
    }

    @Operation(summary = "Update Account Details REST API",
            description = "REST API to update loan details based on a account number")
    @ApiResponses({
            @ApiResponse( responseCode = "200", description = "HTTP Status OK"),
            @ApiResponse( responseCode = "417", description = "Expectation Failed"),
            @ApiResponse( responseCode = "500", description = "HTTP Status Internal Server Error",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
            )
    })
    @PutMapping("/update")
    public ResponseEntity<ResponseDTO> updateLoan(@RequestBody @Valid LoanDTO loanDTO) {
        boolean isUpdated = loanService.updateAccount(loanDTO);
        if (isUpdated) {
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseDTO("200", "Request processed successfully"));
        } else {
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseDTO("500", "Update operation failed. Please try again or contact Dev team"));
        }
    }
    @Operation( summary = "Delete loan details REST API",
            description = "REST API to delete loan details based on a mobile number")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "HTTP Status OK"),
            @ApiResponse(responseCode = "417", description = "Expectation Failed"),
            @ApiResponse(responseCode = "500", description = "HTTP Status Internal Server Error",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
            )
    })
    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDTO> deleteLoan(@RequestParam
              @Pattern(regexp = "(^$|[0-9]{10})", message = "Phone number must be 10 digit")
                        String mobileNumber) {
            boolean isDeleted = loanService.deleteLoan(mobileNumber);
            if (isDeleted)
                return ResponseEntity.status(HttpStatus.OK)
                .body(new ResponseDTO("200", "Request processed successfully"));
            else
                return ResponseEntity.status(HttpStatus.OK)
                .body(new ResponseDTO("500", "Delete operation failed. Please try again or contact Dev team"));
        }

}
