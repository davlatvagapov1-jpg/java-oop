package geometry2d;

import exceptions.InvalidSizeException;

public class Rectangle implements Figure {

    private final double width;
    private final double height;

    public Rectangle(double width, double height) throws InvalidSizeException {
        this.width = Sizes.requirePositive("ширина", width);
        this.height = Sizes.requirePositive("высота", height);
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public double perimeter() {
        return 2 * (width + height);
    }

    @Override
    public String toString() {
        return String.format("Прямоугольник (%.2f x %.2f)", width, height);
    }
}
