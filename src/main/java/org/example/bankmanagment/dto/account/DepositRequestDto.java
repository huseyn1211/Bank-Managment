package org.example.bankmanagment.dto.account;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DepositRequestDto {
    @NotBlank(message = "Account number cannot be blank")
    private String accountNumber;

    @Positive(message = "Amount must be positive")
    private BigDecimal amount;
}