package org.arcctg.lab3_oop.editors;

import java.util.List;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import org.arcctg.lab3_oop.shapes.RectShape;
import org.arcctg.lab3_oop.shapes.Shape;

public class RectEditor extends ShapeEditor {

    public RectEditor(GraphicsContext gc, List<Shape> shapes) {
        super(gc, shapes);
    }

    @Override
    public void onLBUp(MouseEvent event) {
        RectShape rect = new RectShape();
        rect.set(startX, startY, event.getX(), event.getY());
        addShape(rect);
        onPaint();
    }

    @Override
    public void onMouseMove(MouseEvent event) {
        super.onMouseMove(event);

        double x = Math.min(startX, event.getX());
        double y = Math.min(startY, event.getY());
        double width = Math.abs(event.getX() - startX);
        double height = Math.abs(event.getY() - startY);

        gc.strokeRect(x, y, width, height);
    }
}