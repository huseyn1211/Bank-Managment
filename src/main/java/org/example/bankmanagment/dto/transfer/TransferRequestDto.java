package org.example.bankmanagment.dto.transfer;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class TransferRequestDto {
    @NotBlank(message = "Sender account number cannot be blank")
    private String fromAccountNumber;

    @NotBlank(message = "Receiver account number cannot be blank")
    private String toAccountNumber;

    @Positive(message = "Amount must be positive")
    private BigDecimal amount;
}
