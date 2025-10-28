package Tasks067;

public class Tasks067 {
    // КОНСТАНТЫ ДЛЯ ОПРЕДЕЛЕНИЯ ТИПА ИСКЛЮЧЕНИЯ
    // final - константа, не может быть изменена
    // static - принадлежит классу, а не объекту
    public static final String CHECKED = "checked";       // проверяемые исключения
    public static final String UNCHECKED = "unchecked";   // непроверяемые исключения
    public static final String NONE = "none";             // исключения не было

    public static void main(String[] args) {
        Tasks067 task = new Tasks067();

        // ТЕСТИРОВАНИЕ БЕЗ ИСКЛЮЧЕНИЙ - создание анонимного класса Processor
        // new Processor() { ... } - создание объекта анонимного класса, реализующего интерфейс Processor
        task.processor = new Processor() {
            // РЕАЛИЗАЦИЯ МЕТОДА process() интерфейса Processor
            public Object process() {
                return "success"; // успешное выполнение - нет исключения
            }
        };
        // ВЫЗОВ МЕТОДА ОПРЕДЕЛЕНИЯ ТИПА ИСКЛЮЧЕНИЯ
        // Ожидаемый результат: "none" - исключения не было
        System.out.println("Тест 1: " + task.getExceptionType());
    }

    // ПОЛЕ ДЛЯ ХРАНЕНИЯ ОБЪЕКТА Processor
    // Processor - интерфейс с методом process(), который может бросать исключения
    public Processor processor;

    // МЕТОД ОПРЕДЕЛЯЕТ ТИП ВОЗНИКШЕГО ИСКЛЮЧЕНИЯ
    public String getExceptionType() {
        // БЛОК try-catch ДЛЯ АНАЛИЗА ИСКЛЮЧЕНИЙ
        try {
            // ВЫЗОВ МЕТОДА, КОТОРЫЙ МОЖЕТ БРОСАТЬ ИСКЛЮЧЕНИЯ
            processor.process();

            // ЕСЛИ ИСКЛЮЧЕНИЯ НЕ БЫЛО - выполнение доходит до этой строки
            return NONE;

        } catch (RuntimeException e) {
            // ПЕРЕХВАТ UNCHECKED ИСКЛЮЧЕНИЙ
            // RuntimeException и все его наследники - UNCHECKED исключения
            // Примеры: NullPointerException, IllegalArgumentException, ArrayIndexOutOfBoundsException
            return UNCHECKED;

        } catch (Exception e) {
            // ПЕРЕХВАТ CHECKED ИСКЛЮЧЕНИЙ
            // Все Exception, которые НЕ RuntimeException - CHECKED исключения
            // Примеры: IOException, SQLException, ClassNotFoundException
            return CHECKED;
        }
        // ПОРЯДОК CATCH БЛОКОВ ВАЖЕН:
        // - Сначала более специфичные (RuntimeException)
        // - Потом более общие (Exception)
        // Если поменять местами - блок Exception перехватит ВСЕ исключения
    }
}

// ИНТЕРФЕЙС Processor ДОЛЖЕН БЫТЬ ОПРЕДЕЛЕН ГДЕ-ТО В КОДЕ:
// interface Processor {
//     Object process() throws Exception; // может бросать любые исключения
// }