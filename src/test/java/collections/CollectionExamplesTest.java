package collections;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class CollectionExamplesTest {
    @Test
    void countsRepeatedValues() {
        assertEquals(Map.of("java", 2L, "streams", 1L),
                CollectionExamples.frequencies(List.of("java", "streams", "java")));
    }
}
