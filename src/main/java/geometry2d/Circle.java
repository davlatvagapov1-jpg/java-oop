package geometry2d;

import exceptions.InvalidSizeException;

public class Circle implements Figure {

    private final double radius;

    public Circle(double radius) throws InvalidSizeException {
        this.radius = Sizes.requirePositive("радиус", radius);
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return String.format("Круг (r = %.2f)", radius);
    }
}
