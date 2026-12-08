package collections;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public final class CollectionExamples {
    private CollectionExamples() {
    }

    public static <T> Map<T, Long> frequencies(List<T> values) {
        return values.stream().collect(Collectors.groupingBy(
                Function.identity(), Collectors.counting()));
    }
}
