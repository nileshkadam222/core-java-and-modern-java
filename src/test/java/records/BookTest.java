package records;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class BookTest {
    @Test
    void trimsRecordComponents() {
        assertEquals(new Book("Java", "Ada", 2024),
                new Book(" Java ", " Ada ", 2024));
    }

    @Test
    void rejectsBlankTitle() {
        assertThrows(IllegalArgumentException.class,
                () -> new Book(" ", "Ada", 2024));
    }
}
