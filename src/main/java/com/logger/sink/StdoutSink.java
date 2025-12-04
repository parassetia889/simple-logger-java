package com.logger.sink;

public class StdoutSink implements LogSink{

    @Override
    public void log(String message) {
        System.out.println(message);
    }
}
