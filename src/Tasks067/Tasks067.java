package Tasks067;

public class Tasks067 {
    public static final String CHECKED = "checked";
    public static final String UNCHECKED = "unchecked";
    public static final String NONE = "none";

    public static void main(String[] args) {
        Tasks067 task = new Tasks067();

        // Тестируем разные сценарии
        task.processor = new Processor() {
            public Object process() {
                return "success"; // Нет исключения
            }
        };
        System.out.println("Тест 1: " + task.getExceptionType());
        
    }

    public Processor processor;


    public String getExceptionType() {
        try {
            processor.process();
            return NONE; // Если исключения не было
        } catch (RuntimeException e) {
            return UNCHECKED; // RuntimeException и его подклассы - unchecked
        } catch (Exception e) {
            return CHECKED; // Все остальные Exception - checked
        }
    }
}
