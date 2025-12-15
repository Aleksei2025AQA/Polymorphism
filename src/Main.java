public class Main {
    public static void main(String[] args) {
        Measurable stringLength = new StringLengthAdapter("Hello");

        System.out.println("Длина строки через адаптер: " + stringLength.getLength());
    }
}