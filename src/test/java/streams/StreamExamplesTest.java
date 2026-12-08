package streams;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class StreamExamplesTest {
    @Test
    void filtersThenMapsNames() {
        assertEquals(List.of("CHARLOTTE", "ALEXANDER"),
                StreamExamples.longNamesInUppercase(
                        List.of("Ada", "Charlotte", "Alexander"), 6));
    }
}
