package datetime;

import java.time.LocalDate;
import java.time.Period;

public final class DateTimeExamples {
    private DateTimeExamples() {
    }

    public static LocalDate plusDays(LocalDate date, long days) {
        return date.plusDays(days);
    }

    public static Period ageOn(LocalDate birthDate, LocalDate asOf) {
        return Period.between(birthDate, asOf);
    }
}
