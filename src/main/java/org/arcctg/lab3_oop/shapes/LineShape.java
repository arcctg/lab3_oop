package org.arcctg.lab3_oop.shapes;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class LineShape extends Shape {

    @Override
    public void show(GraphicsContext gc) {
        gc.setLineDashes(0);
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(1);
        gc.strokeLine(xs1, ys1, xs2, ys2);
    }
}