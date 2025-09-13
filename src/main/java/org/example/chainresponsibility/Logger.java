package org.example.chainresponsibility;

public abstract class Logger {
    public Logger nextLogger;
    public void setNextLogger(Logger nextLogger) {
        this.nextLogger = nextLogger;
    }
//    protected Logger getNextLogger() {
//        return nextLogger;
//    }
    public void logMessage(String level, String message) {
        if(handleMessage(level, message)) {
            return;
        }
        else {
            if(nextLogger!=null) {
                nextLogger.logMessage(level,message);
            }
        }
    }
    protected abstract boolean handleMessage(String level, String message) ;
}






