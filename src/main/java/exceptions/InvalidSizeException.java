package exceptions;

public class InvalidSizeException extends Exception {

    private final double value;

    public InvalidSizeException(String parameter, double value) {
        super("Недопустимое значение параметра \"" + parameter + "\": " + value
                + " (ожидается положительное число)");
        this.value = value;
    }

    public double getValue() {
        return value;
    }
}
