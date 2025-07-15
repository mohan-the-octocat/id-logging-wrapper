package com.example.logging.examples;

import com.example.logging.IdLogger;
import com.example.logging.IdLoggerFactory;

public class Example2 {

    private static final IdLogger logger = IdLoggerFactory.getLogger(Example2.class);

    public void doSomethingElse() {
        logger.warn("This is a warning message from Example2.");
        try {
            int x = 1 / 0;
        } catch (Exception e) {
            logger.error("An error occurred in Example2.", e);
        }
    }
}
