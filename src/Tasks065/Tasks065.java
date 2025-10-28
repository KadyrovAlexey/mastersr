package Tasks065;
// ИМПОРТЫ КЛАССОВ ДЛЯ РАБОТЫ С ФАЙЛАМИ И ИСКЛЮЧЕНИЙ
import java.io.BufferedReader;    // для буферизованного чтения
import java.io.FileReader;        // для чтения файлов
import java.io.IOException;       // базовое исключение ввода-вывода
import java.io.FileNotFoundException; // исключение "файл не найден"

public class Tasks065 {
    public static void main(String[] args) {
        // ПОЛУЧЕНИЕ ПУТИ К ФАЙЛУ ИЗ АРГУМЕНТОВ КОМАНДНОЙ СТРОКИ
        // args[0] - первый аргумент при запуске программы: java Tasks065 /path/to/file.txt
        String pathToFile = args[0];

        // МНОГОУРОВНЕВАЯ ОБРАБОТКА РАЗНЫХ ТИПОВ ИСКЛЮЧЕНИЙ
        // Множественные блоки catch для разных типов исключений
        try {
            // ВЫЗОВ МЕТОДА ЧТЕНИЯ ФАЙЛА - может выбросить IOException
            String s = readFile(pathToFile);
            System.out.println(s);

        } catch (FileNotFoundException e) {
            // СПЕЦИФИЧНАЯ ОБРАБОТКА КОНКРЕТНОГО ИСКЛЮЧЕНИЯ - файл не найден
            // FileNotFoundException - более конкретное исключение, наследник IOException
            // Обрабатывается ПЕРВЫМ, так как более специфичное
            System.out.println("файл \"" + pathToFile + "\" не найден");

        } catch (IOException e) {
            // ОБЩАЯ ОБРАБОТКА ДРУГИХ IO ОШИБОК
            // IOException - более общее исключение, обрабатывается ВТОРЫМ
            // Перехватывает все IOException, которые не FileNotFoundException
            System.out.println("произошла ошибка при чтении файла \"" + pathToFile + "\"");
        }
        // ПРОГРАММА ПРОДОЛЖАЕТ РАБОТУ ДАЖЕ ПРИ ОШИБКАХ ЧТЕНИЯ ФАЙЛА
    }

    // МЕТОД ОБЪЯВЛЯЕТ ВОЗМОЖНОСТЬ ВЫБРОСА IOException С ПОМОЩЬЮ throws
    // IOException включает FileNotFoundException и другие IO ошибки
    public static String readFile(String pathToFile) throws IOException {
        // СОЗДАНИЕ РЕСУРСОВ ДЛЯ ЧТЕНИЯ ФАЙЛА
        // FileReader - поток для чтения символов из файла
        // МОЖЕТ ВЫБРОСИТЬ FileNotFoundException если файл не существует
        FileReader fileReader = new FileReader(pathToFile);

        // BufferedReader - буферизует чтение, повышает производительность
        // Оборачивает FileReader для эффективного чтения
        BufferedReader bufferedReader = new BufferedReader(fileReader);

        // StringBuilder - для эффективной конкатенации строк
        // Используется вместо String для избежания создания множества объектов
        StringBuilder stringBuilder = new StringBuilder();
        String currentLine;

        // ЧТЕНИЕ ФАЙЛА ПОСТРОЧНО
        // readLine() - читает строку (без символов новой строки), возвращает null в конце файла
        // МОЖЕТ ВЫБРОСИТЬ IOException при ошибках чтения
        while ((currentLine = bufferedReader.readLine()) != null) {
            stringBuilder.append(currentLine);     // добавление строки
            stringBuilder.append("\n");           // добавление символа новой строки
        }

        // ЗАКРЫТИЕ РЕСУРСОВ ВРУЧНУЮ
        // Важно закрывать ресурсы для освобождения файловых дескрипторов
        bufferedReader.close();
        // fileReader закрывается автоматически при закрытии bufferedReader

        return stringBuilder.toString();
    }
}
// CHECKED ИСКЛЮЧЕНИЯ В ЭТОМ ПРИМЕРЕ:
// - IOException: общие ошибки ввода-вывода
// - FileNotFoundException: файл не существует (наследник IOException)
// ИЕРАРХИЯ: IOException ← FileNotFoundException
// ПРАВИЛО ОБРАБОТКИ: обрабатывать от наиболее специфичных к наиболее общим исключениям
// ПРОБЛЕМА: ресурсы закрываются вручную, лучше использовать try-with-resources
// АЛЬТЕРНАТИВА С try-with-resources:
// try (FileReader fr = new FileReader(path); BufferedReader br = new BufferedReader(fr)) {
//     // автоматическое закрытие
// }