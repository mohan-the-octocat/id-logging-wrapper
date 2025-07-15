package com.example.logging;

import org.apache.logging.log4j.Logger;
import java.util.UUID;

/**
 * A wrapper for a Log4j logger that adds a unique ID to each log message.
 */
public class IdLogger {

    private final Logger logger;

    /**
     * Private constructor to prevent direct instantiation.
     * Use IdLoggerFactory to get an instance of this class.
     * @param logger The underlying Log4j logger.
     */
    IdLogger(Logger logger) {
        this.logger = logger;
    }

    /**
     * Logs a message with the INFO level.
     * @param message The message to log.
     */
    public void info(String message) {
        logger.info(formatMessage(message));
    }

    /**
     * Logs a message with the DEBUG level.
     * @param message The message to log.
     */
    public void debug(String message) {
        logger.debug(formatMessage(message));
    }

    /**
     * Logs a message with the WARN level.
     * @param message The message to log.
     */
    public void warn(String message) {
        logger.warn(formatMessage(message));
    }

    /**
     * Logs a message with the ERROR level.
     * @param message The message to log.
     */
    public void error(String message) {
        logger.error(formatMessage(message));
    }

    /**
     * Logs a message with the ERROR level, including a throwable.
     * @param message The message to log.
     * @param t The throwable to log.
     */
    public void error(String message, Throwable t) {
        logger.error(formatMessage(message), t);
    }

    private String formatMessage(String message) {
        String id = UUID.randomUUID().toString();
        return "[ID: " + id + "] - " + message;
    }
}
