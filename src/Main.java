public class Main {
    public static void main(String[] args) {
        System.out.println("=== Сложение ===\n");

        // 1. 2 + 3/5 + 2.3
        System.out.println("1. 2 + 3/5 + 2.3");
        double result1 = sumAll(2, new Fraction(3, 5), 2.3);
        System.out.println("   Результат: " + result1);

        // 2. 3.6 + 49/12 + 3 + 3/2
        System.out.println("\n2. 3.6 + 49/12 + 3 + 3/2");
        double result2 = sumAll(3.6, new Fraction(49, 12), 3, new Fraction(3, 2));
        System.out.println("   Результат: " + result2);

        // 3. 1/3 + 1
        System.out.println("\n3. 1/3 + 1");
        double result3 = sumAll(new Fraction(1, 3), 1);
        System.out.println("   Результат: " + result3);
    }

    public static double sumAll(Number... numbers) {
        double sum = 0;
        for (Number num : numbers) {
            sum += num.doubleValue();
        }
        return sum;
    }
}