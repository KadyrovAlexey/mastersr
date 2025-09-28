package Task043;

public class Task03Main {
    public static void main(String[] args) {
        ComplexNumber num1 = new ComplexNumber(3, 2);    // 3 + 2i
        ComplexNumber num2 = new ComplexNumber(1, -4);   // 1 - 4i

        // Вычисляем сумму
        ComplexNumber sum = num1.add(num2);
        System.out.println("Первое число: " + num1);
        System.out.println("Второе число: " + num2);
        System.out.println("Сумма: " + sum);

        // Вычисляем произведение
        ComplexNumber product = num1.multiply(num2);
        System.out.println("Произведение: " + product);

        // Проверяем геттеры
        System.out.println("Действительная часть первого числа: " + num1.getReal());
        System.out.println("Мнимая часть первого числа: " + num1.getImaginary());
    }
}
