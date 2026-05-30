package com.algotrading.booking;

import com.algotrading.booking.config.BookingProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(BookingProperties.class)
public class BookingServiceAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(BookingServiceAppApplication.class, args);
    }
}
