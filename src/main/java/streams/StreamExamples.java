package streams;

import java.util.List;

public final class StreamExamples {
    private StreamExamples() {
    }

    public static List<String> longNamesInUppercase(List<String> names, int minimumLength) {
        return names.stream()
                .filter(name -> name.length() >= minimumLength)
                .map(String::toUpperCase)
                .toList();
    }
}
