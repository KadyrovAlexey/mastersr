package com.example.task01;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;

public class Task01Main {
    public static void main(String[] args) {
        Logger logger = Logger.getLogger("myLogger");

        // Устанавливаем уровень INFO
        logger.setLevel(Logger.INFO);

        // Пробуем разные сообщения
        logger.debug("Это отладочное сообщение"); // Не покажется
        logger.info("Программа запущена");
        logger.warning("Что-то пошло не так");
        logger.error("Произошла ошибка!");

        // Проверяем форматирование
        logger.info("Пользователь %s вошел в систему", "Вася");
        logger.warning("Файл %s не найден", "config.txt");

        // Проверяем, что логгер один и тот же
        Logger logger2 = Logger.getLogger("myLogger");
        System.out.println("Это один и тот же логгер: " + (logger == logger2));
    }
}

class Logger {
    // Уровни важности
    public static final String DEBUG = "DEBUG";
    public static final String INFO = "INFO";
    public static final String WARNING = "WARNING";
    public static final String ERROR = "ERROR";

    // Хранилище для логгеров
    private static HashMap<String, Logger> loggers = new HashMap<>();

    private String name;
    private String level;

    // Приватный конструктор
    private Logger(String name) {
        this.name = name;
        this.level = DEBUG; // по умолчанию
    }

    // Статический метод для получения логгера
    public static Logger getLogger(String name) {
        if (loggers.containsKey(name)) {
            return loggers.get(name);
        } else {
            Logger newLogger = new Logger(name);
            loggers.put(name, newLogger);
            return newLogger;
        }
    }

    // Получить имя
    public String getName() {
        return name;
    }

    // Установить уровень
    public void setLevel(String level) {
        this.level = level;
    }

    // Получить уровень
    public String getLevel() {
        return level;
    }

    // Проверить, нужно ли выводить сообщение
    private boolean shouldLog(String messageLevel) {
        String[] levels = {DEBUG, INFO, WARNING, ERROR};
        int messageIndex = -1;
        int currentIndex = -1;

        for (int i = 0; i < levels.length; i++) {
            if (levels[i].equals(messageLevel)) {
                messageIndex = i;
            }
            if (levels[i].equals(level)) {
                currentIndex = i;
            }
        }

        return messageIndex >= currentIndex;
    }

    // Получить текущую дату и время
    private String getCurrentDateTime() {
        Date now = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy.MM.dd HH:mm:ss");
        return dateFormat.format(now);
    }

    // Основной метод для логирования
    private void printLog(String level, String message) {
        if (!shouldLog(level)) {
            return;
        }

        String datetime = getCurrentDateTime();
        String[] parts = datetime.split(" ");
        String date = parts[0];
        String time = parts[1];

        System.out.println("[" + level + "] " + date + " " + time + " " + name + " - " + message);
    }

    // Методы log
    public void log(String level, String message) {
        printLog(level, message);
    }

    public void log(String level, String format, Object... args) {
        String message = String.format(format, args);
        printLog(level, message);
    }

    // Методы для DEBUG
    public void debug(String message) {
        log(DEBUG, message);
    }

    public void debug(String format, Object... args) {
        log(DEBUG, format, args);
    }

    // Методы для INFO
    public void info(String message) {
        log(INFO, message);
    }

    public void info(String format, Object... args) {
        log(INFO, format, args);
    }

    // Методы для WARNING
    public void warning(String message) {
        log(WARNING, message);
    }

    public void warning(String format, Object... args) {
        log(WARNING, format, args);
    }

    // Методы для ERROR
    public void error(String message) {
        log(ERROR, message);
    }

    public void error(String format, Object... args) {
        log(ERROR, format, args);
    }
}