package com.example.demo.logger;

public class AppLogger {

    private static AppLogger instance;

    private AppLogger() {}

    public static synchronized AppLogger getInstance() {
        if (instance == null) {
            instance = new AppLogger();
        }
        return instance;
    }

    public void log(String message) {
        System.out.println("[APP-LOG] " + message);
    }
}
