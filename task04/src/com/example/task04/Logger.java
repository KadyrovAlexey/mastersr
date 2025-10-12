package com.example.task04;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Logger {

    // Простые константы для уровней
    public static final String DEBUG = "DEBUG";
    public static final String INFO = "INFO";
    public static final String WARNING = "WARNING";
    public static final String ERROR = "ERROR";

    // Список всех логгеров
    private static List<Logger> allLoggers = new ArrayList<>();

    private String name;
    private String level;
    private List<MessageHandler> handlers = new ArrayList<>();

    public Logger(String name) {
        this.name = name;
        this.level = DEBUG; // по умолчанию
        allLoggers.add(this);
    }

    // Простой поиск логгера
    public static Logger getLogger(String name) {
        for (Logger logger : allLoggers) {
            if (logger.name.equals(name)) {
                return logger;
            }
        }
        return new Logger(name);
    }

    public String getName() {
        return name;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getLevel() {
        return level;
    }

    // Просто добавляем обработчик в список
    public void addHandler(MessageHandler handler) {
        handlers.add(handler);
    }

    // Проверяем нужно ли логировать
    private boolean needToLog(String messageLevel) {
        String[] levels = {DEBUG, INFO, WARNING, ERROR};
        int messageIndex = -1;
        int currentIndex = -1;

        for (int i = 0; i < levels.length; i++) {
            if (levels[i].equals(messageLevel)) messageIndex = i;
            if (levels[i].equals(level)) currentIndex = i;
        }

        return messageIndex >= currentIndex;
    }

    // Форматируем сообщение
    private String makeMessage(String level, String text) {
        Date now = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy.MM.dd HH:mm:ss");
        String datetime = dateFormat.format(now);
        String[] parts = datetime.split(" ");

        return "[" + level + "] " + parts[0] + " " + parts[1] + " " + name + " - " + text;
    }

    // Основной метод логирования
    private void writeLog(String level, String message) {
        if (!needToLog(level)) return;

        String fullMessage = makeMessage(level, message);

        // Отправляем всем обработчикам
        for (MessageHandler handler : handlers) {
            handler.handle(fullMessage);
        }
    }

    // Методы для каждого уровня
    public void debug(String message) {
        writeLog(DEBUG, message);
    }

    public void info(String message) {
        writeLog(INFO, message);
    }

    public void warning(String message) {
        writeLog(WARNING, message);
    }

    public void error(String message) {
        writeLog(ERROR, message);
    }
}