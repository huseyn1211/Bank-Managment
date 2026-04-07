package org.example.bankmanagment.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.bankmanagment.dto.account.AccountResponseDto;
import org.example.bankmanagment.dto.account.CreateAccountRequestDto;
import org.example.bankmanagment.dto.account.DepositRequestDto;
import org.example.bankmanagment.dto.transfer.TransferRequestDto;
import org.example.bankmanagment.dto.withdraw.WithdrawRequestDto;
import org.example.bankmanagment.entity.UserEntity;
import org.example.bankmanagment.entity.account.AccountEntity;
import org.example.bankmanagment.exception.AccountNotFoundException;
import org.example.bankmanagment.exception.InsufficientBalanceException;
import org.example.bankmanagment.exception.InvalidAmountException;
import org.example.bankmanagment.exception.UnauthorizedAccessException;
import org.example.bankmanagment.exception.UserNotFoundException;
import org.example.bankmanagment.repository.AccountRepository;
import org.example.bankmanagment.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;

    @Transactional
    public AccountResponseDto createAccount(String fin, CreateAccountRequestDto dto) {
        UserEntity user = userRepository.findByFin(fin)
                .orElseThrow(() -> new UserNotFoundException(fin));

        AccountEntity account = AccountEntity.builder()
                .accountNumber(dto.getAccountNumber())
                .balance(BigDecimal.ZERO)
                .user(user)
                .build();

        accountRepository.save(account);

        return AccountResponseDto.builder()
                .accountNumber(account.getAccountNumber())
                .balance(account.getBalance())
                .message("Account created successfully")
                .build();
    }

    @Transactional
    public AccountResponseDto deposit(String fin, DepositRequestDto dto) {
        AccountEntity account = findAccountByNumber(dto.getAccountNumber());

        validateOwnership(account, fin);
        validateAmount(dto.getAmount());

        account.setBalance(account.getBalance().add(dto.getAmount()));

        return AccountResponseDto.builder()
                .accountNumber(account.getAccountNumber())
                .balance(account.getBalance())
                .message("Deposit successful")
                .build();
    }

    @Transactional
    public AccountResponseDto withdraw(String fin, WithdrawRequestDto dto) {
        AccountEntity account = findAccountByNumber(dto.getAccountNumber());

        validateOwnership(account, fin);
        validateAmount(dto.getAmount());
        validateSufficientBalance(account, dto.getAmount());

        account.setBalance(account.getBalance().subtract(dto.getAmount()));

        return AccountResponseDto.builder()
                .accountNumber(account.getAccountNumber())
                .balance(account.getBalance())
                .message("Withdrawal successful")
                .build();
    }

    @Transactional
    public AccountResponseDto transfer(String fin, TransferRequestDto dto) {
        AccountEntity fromAccount = accountRepository
                .findByAccountNumber(dto.getFromAccountNumber())
                .orElseThrow(() -> new AccountNotFoundException(
                        String.format("Sender account not found with number: %s", dto.getFromAccountNumber()), true));

        AccountEntity toAccount = accountRepository
                .findByAccountNumber(dto.getToAccountNumber())
                .orElseThrow(() -> new AccountNotFoundException(
                        String.format("Receiver account not found with number: %s", dto.getToAccountNumber()), true));

        validateOwnership(fromAccount, fin);
        validateAmount(dto.getAmount());
        validateSufficientBalance(fromAccount, dto.getAmount());

        fromAccount.setBalance(fromAccount.getBalance().subtract(dto.getAmount()));
        toAccount.setBalance(toAccount.getBalance().add(dto.getAmount()));

        return AccountResponseDto.builder()
                .accountNumber(fromAccount.getAccountNumber())
                .balance(fromAccount.getBalance())
                .message(String.format("Transfer of %s to account %s successful", 
                        dto.getAmount(), dto.getToAccountNumber()))
                .build();
    }

    public List<AccountResponseDto> getMyAccounts(String fin) {
        UserEntity user = userRepository.findByFin(fin)
                .orElseThrow(() -> new UserNotFoundException(fin));

        return accountRepository.findByUser(user).stream()
                .map(account -> AccountResponseDto.builder()
                        .accountNumber(account.getAccountNumber())
                        .balance(account.getBalance())
                        .build())
                .toList();
    }

    public AccountResponseDto getAccountDetails(String fin, String accountNumber) {
        AccountEntity account = findAccountByNumber(accountNumber);
        validateOwnership(account, fin);

        return AccountResponseDto.builder()
                .accountNumber(account.getAccountNumber())
                .balance(account.getBalance())
                .build();
    }

    private AccountEntity findAccountByNumber(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException(accountNumber));
    }

    private void validateOwnership(AccountEntity account, String fin) {
        if (!account.getUser().getFin().equals(fin)) {
            throw new UnauthorizedAccessException();
        }
    }

    private void validateAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException();
        }
    }

    private void validateSufficientBalance(AccountEntity account, BigDecimal amount) {
        if (account.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalanceException(account.getBalance(), amount);
        }
    }
}
