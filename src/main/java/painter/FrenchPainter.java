package painter;

import javafx.scene.canvas.GraphicsContext;

public class FrenchPainter {
    GraphicsContext graphicsContext;

    public FrenchPainter(GraphicsContext graphicsContext) {
        this.graphicsContext = graphicsContext;
    }


    public void drawRectangle(double x, double y, double w, double h) {
        graphicsContext.strokeRect(x, y, w, h);
    }

    public void drawCircle(double x, double y, double radius) {
        graphicsContext.strokeOval(x - radius, y - radius, 2 * radius, 2 * radius);
    }
}
