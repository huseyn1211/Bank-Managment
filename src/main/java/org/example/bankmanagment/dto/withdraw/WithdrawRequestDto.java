package org.example.bankmanagment.dto.withdraw;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class WithdrawRequestDto {
    @NotBlank(message = "Account number cannot be blank")
    private String accountNumber;

    @Positive(message = "Amount must be positive")
    private BigDecimal amount;
}
