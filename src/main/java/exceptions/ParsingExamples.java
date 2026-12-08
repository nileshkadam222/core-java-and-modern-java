package exceptions;

public final class ParsingExamples {
    private ParsingExamples() {
    }

    public static int parsePositiveInteger(String value) {
        int parsed = Integer.parseInt(value);
        if (parsed <= 0) {
            throw new IllegalArgumentException("value must be positive");
        }
        return parsed;
    }
}
