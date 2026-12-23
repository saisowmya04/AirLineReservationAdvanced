
package com.airline.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.airline")
@EntityScan(basePackages = "com.airline.entity")
@EnableJpaRepositories(basePackages = "com.airline.repository")
public class AirlineReservationApplication {

    public static void main(String[] args) {

        SpringApplication.run(
            AirlineReservationApplication.class,
            args
        );
    }
}
