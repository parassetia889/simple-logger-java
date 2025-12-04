package com.logger.factory;

import com.logger.config.LoggerConfig;
import com.logger.logger.BaseLogger;
import com.logger.logger.SyncLogger;
import com.logger.sink.StdoutSink;

public class LoggerFactory {

    public static BaseLogger getLogger(LoggerConfig config) {
        BaseLogger logger;

        //Get required logger(SYNC or ASYNC)
        // Supporting only SYNC as per now, for the given requirement
        switch (config.getLoggerType().toUpperCase()) {
            case "SYNC" :
                logger = new SyncLogger(config);
                break;
            default :
                throw new IllegalArgumentException("Invalid logger type: " + config.getLoggerType());
        }


        // Get sinks based on config
        if ("STDOUT".equalsIgnoreCase(config.getSinkType())) {
            logger.addSink(new StdoutSink());
        }

        return logger;
    }
}
