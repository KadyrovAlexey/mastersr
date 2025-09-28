package Task044;

public class Point {
    private final int x;
    private final int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Point flip() {
        return new Point(-y, -x);
    }

    public double distance(Point point) {
        int deltaX = this.x - point.getX();
        int deltaY = this.y - point.getY();
        return Math.sqrt(deltaX * deltaX + deltaY * deltaY);
    }

    @Override
    public String toString() {
        return String.format("(%d, %d)", x, y);
    }

    public void print() {
        System.out.println(this.toString());
    }
}
