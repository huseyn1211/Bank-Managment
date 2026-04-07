package org.example.bankmanagment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class BankManagmentApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankManagmentApplication.class, args);
    }
}
