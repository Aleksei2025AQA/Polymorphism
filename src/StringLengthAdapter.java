public class StringLengthAdapter implements Measurable {
    private String text;

    public StringLengthAdapter(String text) {
        this.text = text;
    }

    @Override
    public double getLength() {
        return text.length();
    }

    @Override
    public String toString() {
        return "Строка: \"" + text + "\" (длина: " + text.length() + ")";
    }
}
