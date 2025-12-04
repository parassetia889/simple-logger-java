package com.logger.logger;

import com.logger.config.LoggerConfig;
import com.logger.model.LogLevel;
import com.logger.model.Message;
import com.logger.sink.LogSink;

public class SyncLogger extends BaseLogger {

    public SyncLogger(LoggerConfig config) {
        super(config);
    }

    @Override
    public void log(String content, LogLevel level) {
        if (level.getLevel() < minLevel.getLevel()) {
            return;
        }

        Message msg = new Message(content, level);
        String formattedMsg = formatMessage(msg);

        for (LogSink sink : sinks) {
            sink.log(formattedMsg);
        }
    }
}
