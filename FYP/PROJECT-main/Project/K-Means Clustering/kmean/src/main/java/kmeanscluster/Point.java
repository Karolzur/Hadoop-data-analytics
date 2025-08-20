package kmeanscluster;

public class Point {
    public double x, y;

    public Point(String str) {
        String[] parts = str.trim().split(",");
        this.x = Double.parseDouble(parts[0]);
        this.y = Double.parseDouble(parts[1]);
    }

    public double distance(Point other) {
        return Math.sqrt(Math.pow(x - other.x, 2) + Math.pow(y - other.y, 2));
    }

    public static String toString(double x, double y) {
        return x + "," + y;
    }

    @Override
    public String toString() {
        return x + "," + y;
    }
}
