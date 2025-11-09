package Task01Main;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;


public class Task01Main {
    public static void main(String[] args) throws IOException {
        //здесь вы можете вручную протестировать ваше решение, вызывая реализуемый метод и смотря результат
        // например вот так:


        System.out.println(checkSumOfStream(new ByteArrayInputStream(new byte[]{0x33, 0x45, 0x01})));
    }
    public static int checkSumOfStream(InputStream inputStream) throws IOException {
        int sum = 0;
        int b;

        while ((b = inputStream.read()) != -1) {
            // Умножаем на 2 (это сдвиг влево на 1 бит)
            int temp = sum * 2;

            // Если было переполнение (старший бит "убежал")
            if (sum > 0 && temp < 0) {
                temp = temp + 1;  // Возвращаем убежавший бит в конец
            }

            sum = temp ^ b;
        }

        return sum;
    }
}
