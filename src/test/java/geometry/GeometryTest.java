package geometry;

import exceptions.InvalidSizeException;
import exceptions.MissingBaseException;
import geometry2d.Circle;
import geometry2d.Rectangle;
import geometry3d.Cylinder;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GeometryTest {

    @Test
    void circle() throws InvalidSizeException {
        Circle c = new Circle(1);
        assertEquals(Math.PI, c.area(), 1e-9);
        assertEquals(2 * Math.PI, c.perimeter(), 1e-9);
    }

    @Test
    void rectangle() throws InvalidSizeException {
        Rectangle r = new Rectangle(3, 4);
        assertEquals(12, r.area(), 1e-9);
        assertEquals(14, r.perimeter(), 1e-9);
    }

    @Test
    void cylinderVolume() throws Exception {
        assertEquals(60, new Cylinder(new Rectangle(3, 4), 5).volume(), 1e-9);
        assertEquals(4 * Math.PI * 2, new Cylinder(new Circle(2), 2).volume(), 1e-9);
    }

    @Test
    void invalidSizes() {
        assertThrows(InvalidSizeException.class, () -> new Circle(0));
        assertThrows(InvalidSizeException.class, () -> new Rectangle(2, -1));
        assertThrows(InvalidSizeException.class, () -> new Circle(Double.NaN));
        assertThrows(InvalidSizeException.class, () -> new Cylinder(new Circle(1), -3));
    }

    @Test
    void missingBase() {
        assertThrows(MissingBaseException.class, () -> new Cylinder(null, 1));
    }
}
