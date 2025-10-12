package Task042;

public class Task02Main {
    public static  void main(String[] args){
        TimeSpan time1 = new TimeSpan(1, 100, 80); // 1 час, 100 минут, 80 секунд
        System.out.println("Время 1: " + time1);

        TimeSpan time2 = new TimeSpan(0, 30, 45);
        System.out.println("Время 2: " + time2);

        // Пробуем сложить время
        time1.add(time2);
        System.out.println("После сложения: " + time1);

        // Пробуем вычесть время
        time1.subtract(time2);
        System.out.println("После вычитания: " + time1);

        // Проверяем геттеры
        System.out.println("Часы: " + time1.getHours());
        System.out.println("Минуты: " + time1.getMinutes());
        System.out.println("Секунды: " + time1.getSeconds());
    }
}
