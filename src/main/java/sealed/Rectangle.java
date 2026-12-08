package sealed;

public record Rectangle(double width, double height) implements Shape {
    public Rectangle {
        if (!Double.isFinite(width) || !Double.isFinite(height)
                || width < 0 || height < 0) {
            throw new IllegalArgumentException("dimensions must be finite and non-negative");
        }
    }
}
