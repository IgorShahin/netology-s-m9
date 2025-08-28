package ru.netology.logging;

import java.time.LocalDateTime;

public class SmartLogger implements Logger {
    private long counter = 0;

    @Override
    public void log(String msg) {
        counter++;
        String text = String.valueOf(msg);
        boolean hasError = text.toLowerCase().contains("error");
        String level = hasError ? "ERROR" : "INFO";
        System.out.println(level + "#" + counter + " [" + LocalDateTime.now() + "] " + text);
    }
}
