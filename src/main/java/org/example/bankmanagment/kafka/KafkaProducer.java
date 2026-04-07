package org.example.bankmanagment.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.bankmanagment.config.AppProperties;
import org.example.bankmanagment.dto.kafka.UserEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class KafkaProducer {

    private final KafkaTemplate<String, UserEvent> kafkaTemplate;
    private final AppProperties appProperties;

    public void sendUserEvent(UserEvent userEvent) {
        String topic = appProperties.getKafka().getTopic().getUserEvents();

        kafkaTemplate.send(topic, userEvent.getFin(), userEvent)
                .whenComplete((result, ex) -> {
                    if (ex == null) {
                        log.info("Sent message=[{}] with offset=[{}]",
                                userEvent, result.getRecordMetadata().offset());
                    } else {
                        log.error("Unable to send message=[{}] due to: {}",
                                userEvent, ex.getMessage());
                    }
                });
    }
}
