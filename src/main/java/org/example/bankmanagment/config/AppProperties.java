package org.example.bankmanagment.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "app")
public class AppProperties {

    private Jwt jwt = new Jwt();
    private Kafka kafka = new Kafka();
    private Cors cors = new Cors();

    @Getter
    @Setter
    public static class Jwt {
        private String secret;
        private long expirationMs;
    }

    @Getter
    @Setter
    public static class Kafka {
        private Topic topic = new Topic();

        @Getter
        @Setter
        public static class Topic {
            private String userEvents;
        }
    }

    @Getter
    @Setter
    public static class Cors {
        private String allowedOrigins;
    }
}
