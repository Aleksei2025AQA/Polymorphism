public class PolyLine {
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

    public double length() {
        double totalLength = 0;
        for (int i = 0; i < points.length - 1; i++) {
            totalLength += points[i].distanceTo(points[i + 1]);
        }
        return totalLength;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Ломаная: ");
        for (int i = 0; i < points.length; i++) {
            sb.append(points[i]);
            if (i < points.length - 1) {
                sb.append(" -> ");
            }
        }
        return sb.toString();
    }
}
