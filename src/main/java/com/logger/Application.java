package com.logger;

import com.logger.config.LoggerConfig;
import com.logger.factory.LoggerFactory;
import com.logger.logger.BaseLogger;
import com.logger.model.LogLevel;

public class Application {
    public static void main(String[] args) {

        // Initialize the Library
        LoggerConfig config = new LoggerConfig(
                "dd-MM-yyyy-HH-mm-ss",
                LogLevel.INFO,
                "STDOUT",
                "SYNC"
        );

        //Get instance
        BaseLogger logger = LoggerFactory.getLogger(config);

        //Use the logger
        System.out.println("-----Starting Logging-----");
        logger.debug("This should be hidden"); //Will be discarded due to log level
        logger.info("Logger started successfully......");
        logger.warn("Disk space is running low!!");
        logger.error("Database connection failed");
        logger.fatal("System Crash");
    }
}
