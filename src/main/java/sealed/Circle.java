package sealed;

public record Circle(double radius) implements Shape {
    public Circle {
        if (!Double.isFinite(radius) || radius < 0) {
            throw new IllegalArgumentException("radius must be finite and non-negative");
        }
    }
}
