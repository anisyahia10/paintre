package painter;

import org.info.painter.EnglishPainter;

import javafx.geometry.Point2D;
import org.info.painter.EnglishPainter;
import javafx.geometry.Point2D;

public class EnglishPainterAdapter implements Painter {
    private final EnglishPainter englishPainter;

    public EnglishPainterAdapter(EnglishPainter englishPainter) {
        this.englishPainter = englishPainter;
    }

    @Override
    public void drawRectangle(double x, double y, double w, double h) {
        // Convertir les coordonnées du coin supérieur gauche et du coin inférieur droit
        Point2D p1 = new Point2D(x, y);
        Point2D p2 = new Point2D(x + w, y + h);
        englishPainter.paintRectangle(p1,p2);
    }

    @Override
    public void drawCircle(double x, double y, double radius) {
        // Convertir les coordonnées et le rayon en un point et rayon pour EnglishPainter
        Point2D center = new Point2D(x, y);
        Point2D r = new Point2D(x+radius, y);
        englishPainter.paintCircle(center ,r);
    }
}

