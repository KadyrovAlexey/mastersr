package Task044;

public class Task04Main {
    public static void main(String[] args) {
        Point p1 = new Point(1, 1);
        Point p2 = new Point(4, 4);
        Point p3 = new Point(2, 2);
        Point p4 = new Point(1, 3);

        Line line = new Line(p1, p2);

        System.out.println(line);
        System.out.println("Точка " + p3 + " на прямой: " + line.isCollinearLine(p3));
        System.out.println("Точка " + p4 + " на прямой: " + line.isCollinearLine(p4));
    }
}
