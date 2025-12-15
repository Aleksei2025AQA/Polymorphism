public class PolyLine implements Measurable {
    protected Point[] points;

    public PolyLine(Point[] points) {
        if (points == null || points.length < 2) {
            throw new IllegalArgumentException("Ломаная должна содержать минимум 2 точки");
        }
        this.points = new Point[points.length];
        for (int i = 0; i < points.length; i++) {
            this.points[i] = points[i];
        }
    }

    @Override
    public double getLength() {
        double totalLength = 0;
        for (int i = 0; i < points.length - 1; i++) {
            totalLength += points[i].distanceTo(points[i + 1]);
        }
        return totalLength;
    }

    @Override
    public String toString() {
        return "Обычная ломаная";
    }
}