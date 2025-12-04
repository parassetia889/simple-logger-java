package com.logger.logger;

import com.logger.config.LoggerConfig;
import com.logger.model.LogLevel;
import com.logger.model.Message;
import com.logger.sink.LogSink;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public abstract class BaseLogger {

    protected LogLevel minLevel;
    protected List<LogSink> sinks;
    protected DateTimeFormatter dateFormatter;

    public BaseLogger(LoggerConfig config) {
        this.minLevel = config.getLogLevel();
        this.dateFormatter = DateTimeFormatter.ofPattern(config.getTsFormat());
        this.sinks = new ArrayList<>();
    }

    public void addSink(LogSink sink) {
        this.sinks.add(sink);
    }

    //The Abstract method to decide how to process the message
    public abstract void log(String content, LogLevel level);

    public void debug(String content) { log(content, LogLevel.DEBUG); }
    public void info(String content)  { log(content, LogLevel.INFO); }
    public void warn(String content)  { log(content, LogLevel.WARN); }
    public void error(String content) { log(content, LogLevel.ERROR); }
    public void fatal(String content) { log(content, LogLevel.FATAL); }

    //Formatting log message
    protected String formatMessage(Message msg) {
        String timestamp = LocalDateTime.now().format(dateFormatter);
        return timestamp+" [" +msg.getLevel()+ "] "+ msg.getContent();
    }
}
