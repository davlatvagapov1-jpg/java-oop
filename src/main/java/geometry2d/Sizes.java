package geometry2d;

import exceptions.InvalidSizeException;

public final class Sizes {

    private Sizes() {
    }

    public static double requirePositive(String parameter, double value) throws InvalidSizeException {
        if (!(value > 0) || Double.isInfinite(value)) {
            throw new InvalidSizeException(parameter, value);
        }
        return value;
    }
}
