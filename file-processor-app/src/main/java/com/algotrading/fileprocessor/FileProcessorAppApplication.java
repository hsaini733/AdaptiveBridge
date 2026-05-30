package com.algotrading.fileprocessor;

import com.algotrading.fileprocessor.config.FileProcessorProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(FileProcessorProperties.class)
public class FileProcessorAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(FileProcessorAppApplication.class, args);
    }
}
