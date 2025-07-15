package com.example.logging.examples;

import com.example.logging.IdLogger;
import com.example.logging.IdLoggerFactory;

public class Main {

    private static final IdLogger logger = IdLoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("Starting the application.");

        Example1 example1 = new Example1();
        example1.doSomething();

        Example2 example2 = new Example2();
        example2.doSomethingElse();

        logger.info("Application finished.");
    }
}
