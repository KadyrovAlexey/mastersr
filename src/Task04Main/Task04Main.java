package Task04Main;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


public class Task04Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        String line;
        double total = 0.0;

        // читаем построчно
        while ((line = reader.readLine()) != null) {
            // разбиваем строку на слова
            String[] words = line.split(" ");

            for (String word : words) {
                // убираем лишние пробелы
                word = word.trim();

                // проверяем каждое слово - можно ли его превратить в число
                if (isNumber(word)) {
                    // заменяем запятые на точки для правильного формата
                    String numberStr = word.replace(',', '.');
                    double num = Double.parseDouble(numberStr);
                    total += num;
                }
            }
        }

        // выводим результат с 6 знаками после запятой
        System.out.printf("%.6f%n", total);
    }
    public static boolean isNumber(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }

        // заменяем запятые на точки для проверки
        str = str.replace(',', '.');

        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
