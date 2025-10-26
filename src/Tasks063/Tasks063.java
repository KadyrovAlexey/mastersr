package Tasks063;

import java.io.IOException;

public class Tasks063 {
        public static void main(String[] args) {
           try {
               throwCheckedException();

           } catch (Exception e) {
               System.out.println("Поймали checked исключение: " + e.getMessage());
               e.printStackTrace();
           }

        }


        public static void throwCheckedException() throws IOException{
            throw new IOException("File not found exception");

        }
}
