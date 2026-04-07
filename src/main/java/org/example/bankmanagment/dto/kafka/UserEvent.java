package org.example.bankmanagment.dto.kafka;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Builder
public class UserEvent {


    public UserEvent() {}

    private String fin;
    private String action; // REGISTER, LOGIN, LOGOUT
    private String status; // SUCCESS, FAILED
    private String message;
    private LocalDateTime timestamp;
}
