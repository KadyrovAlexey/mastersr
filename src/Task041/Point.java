package Task041;

public class Point {
    int x;
    int y;

    void flip(){
        int tepm = -this.x;
        this.x = -this.y;
        this.y = tepm;
    }

    double distance(Point point){
        int deltaX = this.x - point.x;
        int deltaY = this.y - point.y;
        return Math.sqrt(deltaX * deltaX + deltaY * deltaY);
    }
    public String toString() {
        return String.format("(%d, %d)", x, y);
    }
    void print() {
        String pointToString = String.format("(%d, %d)", x, y);
        System.out.println(pointToString);
    }
}
