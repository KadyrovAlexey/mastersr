package TAsks061;

public class Tasks061 {
    public static void main(String[] args) {
        // ВЫЗОВ МЕТОДА БЕЗ ОБРАБОТКИ ИСКЛЮЧЕНИЯ → ПРОГРАММА УПАДЕТ
        // UNCHECKED ИСКЛЮЧЕНИЕ: компилятор не требует обработки, наследуется от RuntimeException
        // NullPointerException: возникает при вызове метода или обращении к полю у null-ссылки
        codeWithNPE();
    }

    static void codeWithNPE() {
        // String - класс для работы со строками, null - специальное значение "пустая ссылка"
        String str = null;        // ПЕРЕМЕННАЯ = NULL (нет реального объекта в памяти)

        // length() - метод String, возвращает длину строки
        // Вызов метода у null → JVM не может найти объект для вызова метода → NullPointerException
        str.length();
    }
}
// ИЕРАРХИЯ: Object → Throwable → Exception → RuntimeException → NullPointerException
// UNCHECKED ИСКЛЮЧЕНИЯ: NullPointerException, IllegalArgumentException, ArrayIndexOutOfBoundsException и др.
// ПРИЧИНА: ошибка программиста - работа с неинициализированной ссылкой
// ПОВЕДЕНИЕ: программа аварийно завершается, если исключение не перехвачено
        /*
        Результат
        Stack Trace (трассировка стека) - это "след преступления" в программировании. Он показывает полный путь, который прошла программа до момента ошибки

        Exception in thread "main" java.lang.NullPointerException: Cannot invoke "String.length()" because "str" is null
	        at TAsks061.Tasks061.codeWithNPE(Tasks061.java:14)
	        at TAsks061.Tasks061.main(Tasks061.java:8)

         */
