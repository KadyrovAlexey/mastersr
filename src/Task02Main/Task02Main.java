package Task02Main;

import java.io.IOException;

public class Task02Main {
    public static void main(String[] args) throws IOException {
        int current;
        int previous = -1;

        while ((current = System.in.read()) != -1) {
            if (previous == '\r' && current == '\n') {
                System.out.write('\n');
                previous = -1;
            } else {
                if (previous != -1) {
                    System.out.write(previous);
                }
                previous = current;
            }
        }

        if (previous != -1) {
            System.out.write(previous);
        }

        System.out.flush();
    }
}
