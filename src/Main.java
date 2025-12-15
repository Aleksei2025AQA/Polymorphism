public class Main {
    public static void main(String[] args) {
        Fraction f1 = new Fraction(1, 2);
        Fraction f2 = new Fraction(3, 4);

        Number n1 = f1;
        Number n2 = f2;

        System.out.println("Дробь " + f1 + ":");
        System.out.println("int: " + n1.intValue());
        System.out.println("double: " + n1.doubleValue());

        System.out.println("\nДробь " + f2 + ":");
        System.out.println("int: " + n2.intValue());
        System.out.println("double: " + n2.doubleValue());
    }
}