public class ClosedPolyLine extends PolyLine {

    public ClosedPolyLine(Point[] points) {
        super(points);
        if (points[0].x != points[points.length - 1].x ||
                points[0].y != points[points.length - 1].y) {
            throw new IllegalArgumentException("Замкнутая ломаная должна начинаться и заканчиваться в одной точке");
        }
    }

    @Override
    public double getLength() {
        double closedLength = 0;
        for (int i = 0; i < points.length; i++) {
            Point current = points[i];
            Point next = points[(i + 1) % points.length];
            closedLength += current.distanceTo(next);
        }
        return closedLength;
    }

    @Override
    public String toString() {
        return "Замкнутая ломаная";
    }
}