package Task045;
import java.util.ArrayList;
import java.util.List;

public class PolygonalLine {
    private List<Point> points;

    public PolygonalLine() {
        this.points = new ArrayList<Point>();
    }
    public void addPoint(Point point) {
        this.points.add(point);
    }

    public void addPoint(double x, double y) {

        Point newPoint = new Point(x, y);
        this.points.add(newPoint);
    }

    public double getLength() {
        if (this.points.size() < 2) {
            return 0.0;
        }

        double totalLength = 0.0;
        for (int i = 0; i < this.points.size() - 1; i++) {
            // Берем две соседние точки
            Point point1 = this.points.get(i);
            Point point2 = this.points.get(i + 1);
            double deltaX = point2.getX() - point1.getX();
            double deltaY = point2.getY() - point1.getY();
            double segmentLength = Math.sqrt(deltaX * deltaX + deltaY * deltaY);
            totalLength += segmentLength;
        }

        return totalLength;
    }

    public int getNumberOfPoints() {
        return this.points.size();
    }
    public Point getPoint(int index) {
        return this.points.get(index);
    }
}

