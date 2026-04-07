package org.example.bankmanagment.kafka;

import lombok.extern.slf4j.Slf4j;
import org.example.bankmanagment.dto.kafka.UserEvent;
import org.example.bankmanagment.util.AppConstants;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class KafkaConsumer {

    @KafkaListener(topics = "${app.kafka.topic.user-events}", groupId = "${spring.kafka.consumer.group-id}")
    public void consumeUserEvent(UserEvent userEvent) {
        log.info("KAFKA CONSUMER: Received user event -> {}", userEvent);

        switch (userEvent.getAction()) {
            case AppConstants.ACTION_REGISTER ->
                    log.info("Sending welcome email to FIN: {}", userEvent.getFin());
            case AppConstants.ACTION_LOGIN, AppConstants.ACTION_LOGIN_JWT ->
                    log.info("Updating last login timestamp for FIN: {}", userEvent.getFin());
            default ->
                    log.warn("Unknown action type: {}", userEvent.getAction());
        }
    }
}
