package com.kohls.automation.utils;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;

public class Log {
    public static Logger logger;

    public static void startLog(Class<?> clazz) {
        logger = Logger.getLogger(clazz);
        PropertyConfigurator.configure("src/main/resources/log4j.properties");
    }

    public static void info(String message) {
        logger.info(message);
    }

    public static void error(String message) {
        logger.error(message);
    }

    public static void warn(String message) {
        logger.warn(message);
    }

    public static void debug(String message) {
        logger.debug(message);
    }
}
