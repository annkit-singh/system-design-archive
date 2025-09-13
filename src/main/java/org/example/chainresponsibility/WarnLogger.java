package org.example.chainresponsibility;

class WarnLogger extends Logger{

    @Override
    protected boolean handleMessage(String level, String message) {
        if("WARN".equals(level)){
            System.out.println("WARN - "+message);
            return true;
        }
//        Logger nextLogger = getNextLogger();
        if(nextLogger!=null) {
            nextLogger.logMessage(level,message);
        }
        return false;
    }
}