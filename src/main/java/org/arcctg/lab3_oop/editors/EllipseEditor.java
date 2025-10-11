package org.arcctg.lab3_oop.editors;

import java.util.List;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import org.arcctg.lab3_oop.shapes.EllipseShape;
import org.arcctg.lab3_oop.shapes.Shape;

public class EllipseEditor extends ShapeEditor {

    public EllipseEditor(GraphicsContext gc, List<Shape> shapes) {
        super(gc, shapes);
    }

    @Override
    public void onLBUp(MouseEvent event) {
        EllipseShape ellipse = new EllipseShape();
        ellipse.set(startX, startY, event.getX(), event.getY());
        addShape(ellipse);
        onPaint();
    }

    @Override
    public void onMouseMove(MouseEvent event) {
        super.onMouseMove(event);

        double radiusX = Math.abs(event.getX() - startX);
        double radiusY = Math.abs(event.getY() - startY);
        double x = startX - radiusX;
        double y = startY - radiusY;
        double width = radiusX * 2;
        double height = radiusY * 2;

        gc.strokeOval(x, y, width, height);
    }
}