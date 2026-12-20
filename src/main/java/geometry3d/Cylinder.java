package geometry3d;

import exceptions.InvalidSizeException;
import exceptions.MissingBaseException;
import geometry2d.Figure;
import geometry2d.Sizes;

public class Cylinder {

    private final Figure base;
    private final double height;

    public Cylinder(Figure base, double height) throws MissingBaseException, InvalidSizeException {
        if (base == null) {
            throw new MissingBaseException();
        }
        this.base = base;
        this.height = Sizes.requirePositive("высота цилиндра", height);
    }

    public Figure getBase() {
        return base;
    }

    public double getHeight() {
        return height;
    }

    public double volume() {
        return base.area() * height;
    }

    public double lateralArea() {
        return base.perimeter() * height;
    }

    @Override
    public String toString() {
        return String.format("Цилиндр (основание: %s, h = %.2f)", base, height);
    }
}
