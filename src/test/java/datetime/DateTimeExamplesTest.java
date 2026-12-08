package datetime;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.time.Period;
import org.junit.jupiter.api.Test;

class DateTimeExamplesTest {
    @Test
    void usesImmutableDateAndTimeValues() {
        assertEquals(LocalDate.of(2025, 1, 2),
                DateTimeExamples.plusDays(LocalDate.of(2025, 1, 1), 1));
        assertEquals(Period.ofYears(30),
                DateTimeExamples.ageOn(
                        LocalDate.of(1995, 1, 1), LocalDate.of(2025, 1, 1)));
    }
}
