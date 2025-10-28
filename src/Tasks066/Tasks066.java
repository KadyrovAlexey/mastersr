
package Tasks066;

public class Tasks066 {
    public static void main(String[] args) {
        // СОЗДАНИЕ ОБЪЕКТА И ВЫЗОВ МЕТОДА ДЛЯ АНАЛИЗА СТЕКА ВЫЗОВОВ
        // new Tasks066() - создание экземпляра класса Tasks066
        // .printMethodName() - вызов метода у созданного объекта
        new Tasks066().printMethodName();
        // ЦЕЛЬ: определить какой метод вызвал printMethodName()
        // ОЖИДАЕМЫЙ РЕЗУЛЬТАТ: "main" - так как main вызвал printMethodName()
    }

    // МЕТОД ДЛЯ ПЕЧАТИ ИМЕНИ ВЫЗВАВШЕГО МЕТОДА
    void printMethodName() {
        // ПОЛУЧЕНИЕ ТРАССИРОВКИ СТЕКА ТЕКУЩЕГО ПОТОКА
        // Thread.currentThread() - получение ссылки на текущий поток выполнения
        // getStackTrace() - метод, возвращающий массив StackTraceElement
        // StackTraceElement - объект, представляющий один элемент стека вызовов
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        // СТЕК ВЫЗОВОВ - это "след" выполнения программы, показывающий цепочку методов
        // Формируется при каждом вызове метода и содержит информацию о классе, методе, файле, строке

        // АНАЛИЗ МАССИВА StackTraceElement:
        // Элементы массива идут в порядке от САМОГО НОВОГО вызова к САМОМУ СТАРОМУ
        // [0] - getStackTrace() - текущий вызов (самый новый)
        // [1] - printMethodName() - метод, в котором мы находимся
        // [2] - main() - метод, который вызвал printMethodName() (то что нам нужно)
        // [3]... - более ранние вызовы (если есть)

        // Элемент с индексом 0 - getStackTrace() - вызов метода получения стека
        // Элемент с индексом 1 - текущий метод printMethodName() - где мы сейчас выполняемся
        // Элемент с индексом 2 - метод, который вызвал printMethodName() - это то, что нам нужно
        if (stackTrace.length >= 3) {
            // ПОЛУЧЕНИЕ ИМЕНИ МЕТОДА ИЗ ЭЛЕМЕНТА СТЕКА
            // stackTrace[2] - третий элемент массива (вызывающий метод)
            // getMethodName() - возвращает имя метода в виде строки
            String callerMethodName = stackTrace[2].getMethodName();
            System.out.println(callerMethodName);
            // В ДАННОМ СЛУЧАЕ: выведет "main", так как main() вызвал printMethodName()
        } else {
            // РЕЗЕРВНАЯ ОБРАБОТКА - если стек слишком короткий
            // Может произойти если метод вызван из необычного контекста
            System.out.println("Не удалось определить вызывающий метод");
        }
    }
}