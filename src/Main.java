public class Main {
    public static void main(String[] args) {
        System.out.println("=== Измерение длины ===\n");

        Point p1 = new Point(0, 0);
        Point p2 = new Point(0, 4);
        Point p3 = new Point(3, 4);
        Point p4 = new Point(3, 0);

        Measurable[] shapes = new Measurable[3];

        shapes[0] = new Line(p1, p2);

        Point[] points1 = {p1, p2, p3, p4};
        shapes[1] = new PolyLine(points1);

        Point[] points2 = {p1, p2, p3, p4, new Point(0, 0)}; // new Point(0, 0) вместо p1
        shapes[2] = new ClosedPolyLine(points2);

        System.out.println("Результаты измерения длины:");
        printLengths(shapes);
    }

    public static void printLengths(Measurable[] measurables) {
        for (int i = 0; i < measurables.length; i++) {
            System.out.println((i + 1) + ". " + measurables[i] +
                    ": длина = " + measurables[i].getLength());
        }
    }
}