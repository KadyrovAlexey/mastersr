package com.example.task04;

public class Task04Main {
    public static void main(String[] args) {
        // Создаем логгер
        Logger logger = Logger.getLogger("myApp");
        logger.setLevel(Logger.INFO);

        // Добавляем обработчики
        logger.addHandler(new ConsoleHandler());
        logger.addHandler(new FileHandler("app.log"));
        logger.addHandler(new RotationFileHandler("rotation"));

        // Создаем MemoryHandler который будет накапливать 3 сообщения
        MemoryHandler memoryHandler = new MemoryHandler(new ConsoleHandler(), 3);
        logger.addHandler(memoryHandler);

        // Тестируем
        logger.debug("Это отладка"); // Не покажется
        logger.info("Программа запущена");
        logger.warning("Мало памяти");
        logger.error("Ошибка базы данных");

        // Принудительно отправляем оставшиеся сообщения из MemoryHandler
        memoryHandler.sendAll();

        System.out.println("Тестирование завершено!");
    }
}
