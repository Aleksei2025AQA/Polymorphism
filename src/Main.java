public class Main {
    public static void main(String[] args) {

        Point p1 = new Point(0, 0);
        Point p2 = new Point(0, 4);
        Point p3 = new Point(3, 4);
        Point p4 = new Point(3, 0);


        System.out.println("1. Обычная ломаная:");
        Point[] points1 = {p1, p2, p3, p4};
        PolyLine polyLine = new PolyLine(points1);
        System.out.println("   " + polyLine);
        System.out.println("   Длина: " + polyLine.length());


        System.out.println("\n2. Замкнутая ломаная:");
        Point[] points2 = {p1, p2, p3, p4, p1};
        ClosedPolyLine closedPolyLine = new ClosedPolyLine(points2);
        System.out.println("   " + closedPolyLine);
        System.out.println("   Длина: " + closedPolyLine.length());

        System.out.println("\n3. Полиморфизм:");
        PolyLine line = closedPolyLine;
        System.out.println("   Через переменную PolyLine: " + line);
        System.out.println("   Длина (вызовется переопределенный метод): " + line.length());


        System.out.println("\n4. Проверка обработки ошибок:");

        try {
            Point[] wrongPoints = {p1, p2, p3};
            new ClosedPolyLine(wrongPoints);
            System.out.println("   ОШИБКА: не должно быть создано");
        } catch (IllegalArgumentException e) {
            System.out.println("   ✓ Ошибка: " + e.getMessage());
        }

        try {
            Point[] tooFewPoints = {p1, p1};
            new ClosedPolyLine(tooFewPoints);
            System.out.println("   ОШИБКА: не должно быть создано");
        } catch (IllegalArgumentException e) {
            System.out.println("   ✓ Ошибка: " + e.getMessage());
        }

    }
}
