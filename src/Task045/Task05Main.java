package Task045;

public class Task05Main {
    public static void main(String[] args) {
        // Создаем ломаную и добавляем точки
        PolygonalLine line = new PolygonalLine();
        line.addPoint(new Point(0, 0));
        line.addPoint(3, 4);
        line.addPoint(6, 0);

        // Проверяем основные методы
        System.out.println("Точк: " + line.getNumberOfPoints());
        System.out.println("Длина: " + line.getLength());

        // Проверяем пустую ломаную
        PolygonalLine emptyLine = new PolygonalLine();
        System.out.println("Длина пустой: " + emptyLine.getLength());
    }
}
