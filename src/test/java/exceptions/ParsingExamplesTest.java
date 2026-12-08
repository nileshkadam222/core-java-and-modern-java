package exceptions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ParsingExamplesTest {
    @Test
    void parsesPositiveValues() {
        assertEquals(42, ParsingExamples.parsePositiveInteger("42"));
    }

    @Test
    void rejectsInvalidAndNonPositiveValues() {
        assertThrows(NumberFormatException.class,
                () -> ParsingExamples.parsePositiveInteger("not a number"));
        assertThrows(IllegalArgumentException.class,
                () -> ParsingExamples.parsePositiveInteger("0"));
    }
}
