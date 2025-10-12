package com.example.task04;

import java.io.FileWriter;
import java.io.IOException;

public class FileHandler implements MessageHandler {

    private String filename;

    public FileHandler(String filename) {
        this.filename = filename;
    }

    @Override
    public void handle(String message) {  // Исправляем на handle
        try {
            FileWriter writer = new FileWriter(filename, true);
            writer.write(message + "\n");
            writer.close();
        } catch (IOException e) {
            System.out.println("Ошибка при записи в файл: " + e.getMessage());
        }
    }
}