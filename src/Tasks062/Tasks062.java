package Tasks062;

public class Tasks062 {
    public static void main(String[] args) {
        // ПЕРЕДАЧА НЕВАЛИДНОГО ПАРАМЕТРА → ВЫЗОВ ИСКЛЮЧЕНИЯ
        // -5 невалидный номер месяца (допустимый диапазон: 1-12)
        System.out.println(getSeason(-5));
    }

    static String getSeason(int monthNumber) {
        // ПРОВЕРКА ВАЛИДНОСТИ ВХОДНЫХ ДАННЫХ (валидация параметров)
        // IllegalArgumentException - исключение для недопустимых аргументов метода
        if(monthNumber <1 || monthNumber > 12) {
            // ЯВНЫЙ ВЫБРОС ИСКЛЮЧЕНИЯ С ПОМОЩЬЮ КЛЮЧЕВОГО СЛОВА throw
            // new IllegalArgumentException() - создание объекта исключения
            // ИНФОРМАТИВНОЕ СООБЩЕНИЕ: помогает в отладке, описывает проблему и ожидаемые значения
            throw new IllegalArgumentException("monthNumber " + monthNumber +
                    " is invalid, month number should be between 1..12");
        }

        // ЛОГИКА ПРИ ВАЛИДНЫХ ДАННЫХ
        // Определение времени года по номеру месяца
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
// ИЕРАРХИЯ: Object → Throwable → Exception → RuntimeException → IllegalArgumentException
// UNCHECKED ИСКЛЮЧЕНИЯ: компилятор не проверяет их обработку
// ЦЕЛЬ: валидация параметров метода на раннем этапе
// ПРИНЦИП: Fail-Fast (быстрое сообщение об ошибке) - лучше упасть сразу, чем работать с неверными данными
// АЛЬТЕРНАТИВЫ: возврат null, возврат специального значения, но исключения более явные