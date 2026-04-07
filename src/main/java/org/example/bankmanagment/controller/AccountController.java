package org.example.bankmanagment.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.bankmanagment.dto.account.AccountResponseDto;
import org.example.bankmanagment.dto.account.CreateAccountRequestDto;
import org.example.bankmanagment.dto.account.DepositRequestDto;
import org.example.bankmanagment.dto.transfer.TransferRequestDto;
import org.example.bankmanagment.dto.withdraw.WithdrawRequestDto;
import org.example.bankmanagment.kafka.KafkaConsumer;
import org.example.bankmanagment.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<AccountResponseDto> createAccount(
            @Valid @RequestBody CreateAccountRequestDto dto,
            Authentication authentication) {

        String fin = authentication.getName();
        AccountResponseDto response = accountService.createAccount(fin, dto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<AccountResponseDto>> getMyAccounts(Authentication authentication) {
        String fin = authentication.getName();
        List<AccountResponseDto> accounts = accountService.getMyAccounts(fin);
        return ResponseEntity.ok(accounts);
    }

    @GetMapping("/{accountNumber}")
    public ResponseEntity<AccountResponseDto> getAccountDetails(
            @PathVariable String accountNumber,
            Authentication authentication) {

        String fin = authentication.getName();
        AccountResponseDto response = accountService.getAccountDetails(fin, accountNumber);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/deposit")
    public ResponseEntity<AccountResponseDto> deposit(
            @Valid @RequestBody DepositRequestDto dto,
            Authentication authentication) {

        String fin = authentication.getName();
        AccountResponseDto response = accountService.deposit(fin, dto);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/withdraw")
    public ResponseEntity<AccountResponseDto> withdraw(
            @Valid @RequestBody WithdrawRequestDto dto,
            Authentication authentication) {

        String fin = authentication.getName();
        AccountResponseDto response = accountService.withdraw(fin, dto);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/transfer")
    public ResponseEntity<AccountResponseDto> transfer(
            @Valid @RequestBody TransferRequestDto dto,
            Authentication authentication) {

        String fin = authentication.getName();
        AccountResponseDto response = accountService.transfer(fin, dto);
        return ResponseEntity.ok(response);
    }
}
