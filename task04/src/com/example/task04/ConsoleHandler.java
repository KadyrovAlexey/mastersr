package com.example.task04;

public class ConsoleHandler implements MessageHandler {

    @Override
    public void handle(String message) {
        // Просто выводим в консоль
        System.out.println(message);
    }
}