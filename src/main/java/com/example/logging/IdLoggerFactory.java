package com.example.logging;

import org.apache.logging.log4j.LogManager;

/**
 * Factory for creating IdLogger instances.
 */
public class IdLoggerFactory {

    /**
     * Gets an IdLogger instance for the specified class.
     * @param clazz The class to get the logger for.
     * @return An IdLogger instance.
     */
    public static IdLogger getLogger(Class<?> clazz) {
        return new IdLogger(LogManager.getLogger(clazz));
    }

    /**
     * Gets an IdLogger instance for the specified name.
     * @param name The name of the logger.
     * @return An IdLogger instance.
     */
    public static IdLogger getLogger(String name) {
        return new IdLogger(LogManager.getLogger(name));
    }
}
