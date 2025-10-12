package com.example.task04;

import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class RotationFileHandler implements MessageHandler {

    private String baseFilename;
    private String currentFilename;
    private int currentHour;

    public RotationFileHandler(String baseFilename) {
        this.baseFilename = baseFilename;
        updateFilename();
    }

    private void updateFilename() {
        // Получаем текущий час
        Date now = new Date();
        SimpleDateFormat hourFormat = new SimpleDateFormat("HH");
        int hour = Integer.parseInt(hourFormat.format(now));

        // Если час изменился - обновляем имя файла
        if (hour != currentHour) {
            currentHour = hour;
            currentFilename = baseFilename + "_" + currentHour + ".log";
        }
    }

    @Override
    public void handle(String message) {
        updateFilename(); // Проверяем не сменился ли час

        try {
            FileWriter writer = new FileWriter(currentFilename, true);
            writer.write(message + "\n");
            writer.close();
        } catch (IOException e) {
            System.out.println("Ошибка при записи в файл: " + e.getMessage());
        }
    }
}