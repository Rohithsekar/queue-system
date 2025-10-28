package com.rohi;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MessageProducer {

    private static final Logger log = LoggerFactory.getLogger(MessageProducer.class);

    public static void main(String[] args) {

        SpringApplication.run(MessageProducer.class, args);
        log.info("MessageProducer application started...");
    }
}
