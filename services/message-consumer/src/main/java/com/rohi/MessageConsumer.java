package com.rohi;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MessageConsumer {

    private static final Logger log = LoggerFactory.getLogger(MessageConsumer.class);

    public static void main(String[] args) {

        SpringApplication.run(MessageConsumer.class, args);
        log.info("MessageConsumer application started...");
    }
}
