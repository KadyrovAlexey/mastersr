package com.example.task04;

import java.util.ArrayList;
import java.util.List;

public class MemoryHandler implements MessageHandler {

    private MessageHandler target;
    private int maxMessages;
    private List<String> messages = new ArrayList<>();

    public MemoryHandler(MessageHandler target, int maxMessages) {
        this.target = target;
        this.maxMessages = maxMessages;
    }

    @Override
    public void handle(String message) {  // Исправляем на handle
        messages.add(message);

        if (messages.size() >= maxMessages) {
            sendAll();
        }
    }

    public void sendAll() {
        for (String msg : messages) {
            target.handle(msg);  // И здесь тоже handle
        }
        messages.clear();
    }
}