package Tasks064;

public class Tasks064 {
    // СОЗДАНИЕ ПОЛЬЗОВАТЕЛЬСКОГО UNCHECKED ИСКЛЮЧЕНИЯ
    // MyException - пользовательский класс исключения
    // extends IllegalArgumentException - наследование от стандартного unchecked исключения
    // Наследование от RuntimeException → UNCHECKED исключение
    // Наследование от Exception → CHECKED исключение
    public static class MyException extends IllegalArgumentException {
        // КОНСТРУКТОР С СООБЩЕНИЕМ - обязательный элемент пользовательского исключения
        // String message - параметр с сообщением об ошибке
        public MyException(String message) {
            // super(message) - вызов конструктора родительского класса IllegalArgumentException
            // Передаем сообщение в родительский класс для стандартной обработки
            super(message);
        }
        // МОЖНО ДОБАВИТЬ ДОПОЛНИТЕЛЬНЫЕ КОНСТРУКТОРЫ:
        // - с причиной исключения (Throwable cause)
        // - с сообщением и причиной
        // МОЖНО ДОБАВИТЬ ДОПОЛНИТЕЛЬНЫЕ ПОЛЯ И МЕТОДЫ для специфичной логики
    }
    public static void main(String[] args) {
        // ТЕСТИРОВАНИЕ СОБСТВЕННОГО ИСКЛЮЧЕНИЯ
        // Передача невалидного параметра для демонстрации работы исключения
        System.out.println(getSeason(-5));

    }

    static String getSeason(int monthNumber) {
        // ИСПОЛЬЗОВАНИЕ СОБСТВЕННОГО ИСКЛЮЧЕНИЯ ВМЕСТО СТАНДАРТНОГО
        // Проверка валидности входного параметра
        if(monthNumber <1 || monthNumber > 12) {
            // ВЫБРОС СОБСТВЕННОГО ИСКЛЮЧЕНИЯ
            // new MyException() - создание объекта пользовательского исключения
            throw new MyException("monthNumber " + monthNumber + " is invalid, month number should be between 1..12");
        }
        if (monthNumber == 12 || monthNumber == 1 || monthNumber == 2) {
            return "зима";
        } else if (monthNumber >= 3 && monthNumber <= 5) {
            return "весна";
        } else if (monthNumber >= 6 && monthNumber <= 8) {
            return "лето";
        } else {
            return "осень";
        }
    }
}
// ЦЕЛИ СОЗДАНИЯ СОБСТВЕННЫХ ИСКЛЮЧЕНИЙ:
// 1. Семантическая ясность - MyException понятнее чем IllegalArgumentException в контексте домена
// 2. Специфичная обработка - можно перехватывать именно MyException отдельно от других IllegalArgumentException
// 3. Дополнительная функциональность - можно добавить поля (errorCode, timestamp), методы, логику
// 4. Группировка ошибок - несколько связанных исключений в одной иерархии
// ВЫБОР БАЗОВОГО КЛАССА:
// - RuntimeException (unchecked) - для ошибок программиста, не требующих обязательной обработки
// - Exception (checked) - для ожидаемых ошибок, требующих обязательной обработки
// - Конкретное исключение (IllegalArgumentException, IOException) - для специализации