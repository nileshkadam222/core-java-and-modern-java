package sealed;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ShapeAreasTest {
    @Test
    void patternSwitchCalculatesAreaForPermittedShapes() {
        assertEquals(4 * Math.PI, ShapeAreas.area(new Circle(2)));
        assertEquals(12, ShapeAreas.area(new Rectangle(3, 4)));
    }

    @Test
    void rejectsNegativeDimensions() {
        assertThrows(IllegalArgumentException.class, () -> new Circle(-1));
    }
}
