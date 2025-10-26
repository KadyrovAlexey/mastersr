package Tasks066;

public class Tasks066 {
    public static void main(String[] args) {
        //здесь вы можете вручную протестировать ваше решение, вызывая реализуемый метод и смотря результат
        // например вот так:

        new Tasks066().printMethodName();

    }

    void printMethodName() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();

        // Элемент с индексом 0 - getStackTrace()
        // Элемент с индексом 1 - текущий метод printMethodName()
        // Элемент с индексом 2 - метод, который вызвал printMethodName() - это то, что нам нужно
        if (stackTrace.length >= 3) {
            String callerMethodName = stackTrace[2].getMethodName();
            System.out.println(callerMethodName);
        } else {
            System.out.println("Не удалось определить вызывающий метод");
        }
    }
}
