package com.logger.config;

import com.logger.model.LogLevel;

public class LoggerConfig {

    private String tsFormat;
    private LogLevel logLevel;
    private String sinkType;
    private String loggerType;

    public LoggerConfig(String tsFormat, LogLevel logLevel, String sinkType, String loggerType){
        this.tsFormat = tsFormat;
        this.logLevel = logLevel;
        this.sinkType = sinkType;
        this.loggerType = loggerType;
    }

    public String getTsFormat() { return tsFormat; }
    public LogLevel getLogLevel() { return logLevel; }
    public String getSinkType() { return sinkType; }
    public String getLoggerType() { return loggerType; }
}
