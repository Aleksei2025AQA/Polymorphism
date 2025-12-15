public class MainPoint3D {
    public static void main(String[] args) {
        System.out.println("=== Тестирование Point и Point3D ===\n");

        System.out.println("1. Создание двумерных точек:");
        Point point2D_1 = new Point(10, 20);
        Point point2D_2 = new Point(30, 40);

        System.out.println("   point2D_1: " + point2D_1);
        System.out.println("   point2D_2: " + point2D_2);

        System.out.println("\n2. Создание трехмерных точек:");
        Point3D point3D_1 = new Point3D(10, 20, 30);
        Point3D point3D_2 = new Point3D(30, 40, 50);

        System.out.println("   point3D_1: " + point3D_1);
        System.out.println("   point3D_2: " + point3D_2);

        System.out.println("\n3. Наследования:");

        Point pointAs2D = point3D_1;
        System.out.println("   Point3D как Point: " + pointAs2D);

        System.out.println("   Координаты point3D_1:");
        System.out.println("     X: " + point3D_1.getX());
        System.out.println("     Y: " + point3D_1.getY());
        System.out.println("     Z: " + point3D_1.getZ());

        System.out.println("\n4. Создание Point3D из Point:");
        Point3D point3D_3 = Point3D.fromPoint(point2D_1, 100);
        System.out.println("   Из " + point2D_1 + " с Z=100: " + point3D_3);

        System.out.println("\n5. Полиморфизм:");

        Point[] points = new Point[4];
        points[0] = new Point(1, 2);
        points[1] = new Point3D(3, 4, 5);
        points[2] = new Point(6, 7);
        points[3] = new Point3D(8, 9, 10);

        System.out.println("   Массив точек:");
        for (int i = 0; i < points.length; i++) {
            System.out.println("     points[" + i + "] = " + points[i]);
        }

        System.out.println("\n6. Проверка отношений классов:");
        System.out.println("   point3D_1 instanceof Point: " + (point3D_1 instanceof Point));
        System.out.println("   point3D_1 instanceof Point3D: " + (point3D_1 instanceof Point3D));
        System.out.println("   point2D_1 instanceof Point3D: " + (point2D_1 instanceof Point3D));

    }
}