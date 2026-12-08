package sealed;

public final class ShapeAreas {
    private ShapeAreas() {
    }

    public static double area(Shape shape) {
        return switch (shape) {
            case Circle circle -> Math.PI * circle.radius() * circle.radius();
            case Rectangle rectangle -> rectangle.width() * rectangle.height();
        };
    }
}
