package com.rohi;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MessageBroker {

    private static final Logger log = LoggerFactory.getLogger(MessageBroker.class);

    public static void main(String[] args) {

        SpringApplication.run(MessageBroker.class, args);
        log.info("MessageBroker application started...");
    }
}
