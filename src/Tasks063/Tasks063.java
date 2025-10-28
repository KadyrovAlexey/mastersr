package Tasks063;

// ИМПОРТ КЛАССА ИСКЛЮЧЕНИЯ: IOException находится в пакете java.io
// IOException - базовый класс для исключений ввода-вывода (файлы, сеть, потоки)
import java.io.IOException;

public class Tasks063 {
    public static void main(String[] args) {
        // ОБЯЗАТЕЛЬНАЯ ОБРАБОТКА CHECKED ИСКЛЮЧЕНИЯ ЧЕРЕЗ try-catch
        // try-catch-finally - конструкция для обработки исключений
        try {
            // ВЫЗОВ МЕТОДА, КОТОРЫЙ ОБЪЯВЛЕН С throws IOException
            // Компилятор требует обработки checked исключений
            throwCheckedException();

        } catch (Exception e) {
            // БЛОК CATCH - выполняется если в try возникло исключение указанного типа
            // Exception e - перехватывает ВСЕ исключения (и checked и unchecked)
            // e - объект исключения, содержит информацию об ошибке

            // getMessage() - метод Throwable, возвращает строку сообщения об ошибке
            System.out.println("Поймали checked исключение: " + e.getMessage());

            // printStackTrace() - метод Throwable, печатает трассировку стека вызовов
            // Показывает полный путь выполнения программы до момента исключения
            // Формат: метод(файл:строка) для каждого вызова в стеке
            e.printStackTrace();
        }
        // ПРОГРАММА ПРОДОЛЖАЕТ РАБОТУ ПОСЛЕ ОБРАБОТКИ ИСКЛЮЧЕНИЯ
    }

    // ОБЪЯВЛЕНИЕ CHECKED ИСКЛЮЧЕНИЯ В SIGNATURE МЕТОДА С ПОМОЩЬЮ throws
    // throws - ключевое слово, указывает какие исключения метод МОЖЕТ выбросить
    // IOException - checked исключение, требует обработки вызывающим кодом
    public static void throwCheckedException() throws IOException {
        // ВЫБРОС CHECKED ИСКЛЮЧЕНИЯ С ПОМОЩЬЮ throw
        // new IOException() - создание объекта исключения
        // "File not found exception" - сообщение об ошибке
        throw new IOException("File not found exception");
    }
}
// CHECKED ИСКЛЮЧЕНИЯ: должны быть обработаны или объявлены в throws
// ИЕРАРХИЯ IOException: Object → Throwable → Exception → IOException
// ПОДКЛАССЫ IOException: FileNotFoundException, EOFException, SocketException и др.
// ИСПОЛЬЗОВАНИЕ: для ожидаемых ошибок внешней среды (файлы, сеть, БД, устройства)
// ОБРАБОТКА: обязательна (try-catch или объявление throws)
// ПРЕИМУЩЕСТВО: компилятор проверяет обработку, нельзя проигнорировать