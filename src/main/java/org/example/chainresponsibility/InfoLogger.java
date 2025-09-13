package org.example.chainresponsibility;

class InfoLogger extends Logger{

    @Override
    protected boolean handleMessage(String level, String message) {
        if("INFO".equals(level)){
            System.out.println("INFO - "+message);
            return true;
        }
        if(nextLogger!=null) {
            nextLogger.logMessage(level,message);
        }
        return false;
    }
}