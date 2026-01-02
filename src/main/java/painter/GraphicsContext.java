package painter;

public class GraphicsContext {
    public void strokeRect(double x, double y, double width, double height) {
        System.out.printf("Drawing rectangle at (%.2f, %.2f) with width %.2f and height %.2f%n", x, y, width, height);
    }

    public void strokeOval(double centerX, double centerY, double width, double height) {
        System.out.printf("Drawing oval at (%.2f, %.2f) with width %.2f and height %.2f%n", centerX, centerY, width, height);
    }
}