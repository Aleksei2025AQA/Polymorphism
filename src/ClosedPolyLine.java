public class ClosedPolyLine extends PolyLine {

    public ClosedPolyLine(Point[] points) {
        super(points);
        if (!points[0].equals(points[points.length - 1])) {
            throw new IllegalArgumentException("Замкнутая ломаная должна начинаться и заканчиваться в одной точке");
        }
    }

    @Override
    public double length() {
        double baseLength = super.length();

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
        StringBuilder sb = new StringBuilder("Замкнутая ломаная: ");
        for (int i = 0; i < points.length; i++) {
            sb.append(points[i]);
            if (i < points.length - 1) {
                sb.append(" -> ");
            }
        }
        return sb.toString();
    }
}
