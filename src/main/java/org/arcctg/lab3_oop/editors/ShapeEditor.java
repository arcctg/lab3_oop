package org.arcctg.lab3_oop.editors;

import java.util.List;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import org.arcctg.lab3_oop.shapes.Shape;

public abstract class ShapeEditor extends Editor {

    protected List<Shape> shapes;
    protected double startX, startY;
    protected GraphicsContext gc;

    protected ShapeEditor(GraphicsContext gc, List<Shape> shapes) {
        this.gc = gc;
        this.shapes = shapes;
    }

    @Override
    public void onLBDown(MouseEvent event) {
        startX = event.getX();
        startY = event.getY();
    }

    @Override
    public void onPaint() {
        gc.clearRect(0, 0, 1000, 1000);

        for (Shape shape : shapes) {
            shape.show(gc);
        }
    }

    @Override
    public void onMouseMove(MouseEvent event) {
        onPaint();
        gc.setStroke(Color.RED);
        gc.setLineWidth(1);
        gc.setLineDashes(5);
    }

    public void addShape(Shape shape) {
        shapes.add(shape);
    }
}