package org.example.chainresponsibility;

class ErrorLogger extends Logger{

    @Override
    protected boolean handleMessage(String level, String message) {
        if("ERROR".equals(level)){
            System.out.println("ERROR - "+message);
            return true;
        }
        if (nextLogger!=null) {
            nextLogger.logMessage(level,message);
        }
        return false;
    }
}