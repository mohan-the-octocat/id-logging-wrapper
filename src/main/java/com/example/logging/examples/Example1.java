package com.example.logging.examples;

import com.example.logging.IdLogger;
import com.example.logging.IdLoggerFactory;

public class Example1 {

    private static final IdLogger logger = IdLoggerFactory.getLogger(Example1.class);

    public void doSomething() {
        logger.info("This is an informational message from Example1.");
        logger.debug("This is a debug message from Example1.");
    }
}
