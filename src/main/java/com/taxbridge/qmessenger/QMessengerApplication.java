package com.taxbridge.qmessenger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
@SpringBootApplication
@EnableScheduling
public class QMessengerApplication {
    public static void main(String[] args) {
        SpringApplication.run(QMessengerApplication.class, args);
    }
}
