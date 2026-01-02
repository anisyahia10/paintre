//package painter;
//
//import javafx.scene.canvas.Canvas;
//import javafx.scene.canvas.GraphicsContext;
//
//public class Truck extends Canvas {
//    public Truck() {
//        super(130, 110);
//        GraphicsContext graphicsContext = this.getGraphicsContext2D();
//        FrenchPainter painter = new FrenchPainter(graphicsContext);
//        draw(painter);
//    }
//
//    private void draw(FrenchPainter painter) {
//        painter.drawRectangle(10.0, 10.0, 70.0, 70.0);
//        painter.drawRectangle(80.0, 45.0, 40.0, 35.0);
//        painter.drawCircle(40.0, 80.0, 10.0);
//        painter.drawCircle(100.0, 80.0, 10.0);
//
//    }
//}

package painter;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import org.info.painter.EnglishPainter;

public class Truck extends Canvas {
    public Truck() {
        super(130, 110);
        GraphicsContext graphicsContext = this.getGraphicsContext2D();
        // Utiliser l'adaptateur pour passer d'EnglishPainter à Painter
        Painter painter = new EnglishPainterAdapter(new EnglishPainter(graphicsContext));
        draw(painter);
    }

    private void draw(Painter painter) {
        painter.drawRectangle(10.0, 10.0, 70.0, 70.0);
        painter.drawRectangle(80.0, 45.0, 40.0, 35.0);
        painter.drawCircle(40.0, 80.0, 10.0);
        painter.drawCircle(100.0, 80.0, 10.0);
    }
}


