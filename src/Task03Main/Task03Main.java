package Task03Main;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

public class Task03Main {
    public static void main(String[] args) throws IOException {
        //здесь вы можете вручную протестировать ваше решение, вызывая реализуемый метод и смотря результат
        // например вот так:
        System.out.println(readAsString(new FileInputStream("task03/src/com/example/task03/input.test"), Charset.forName("KOI8-R")));
    }
    public static String readAsString(InputStream inputStream, Charset charset) throws IOException {
        // Читаем все байты из потока
        byte[] allBytes = inputStream.readAllBytes();
        // превращаем байты в текст с правильной кодировкой
        String text = new String(allBytes, charset);
        return  text;
    }
}
