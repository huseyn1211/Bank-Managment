package org.example.bankmanagment.dto.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserLoginRequestDto {
    @NotBlank(message = "FIN cannot be blank")
    @Size(min = 7, max = 7, message = "FIN must be exactly 7 characters")
    private String fin;

    @NotBlank(message = "Password cannot be blank")
    private String password;
}
