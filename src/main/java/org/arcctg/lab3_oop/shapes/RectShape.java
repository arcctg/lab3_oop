package org.arcctg.lab3_oop.shapes;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class RectShape extends Shape {

    @Override
    public void show(GraphicsContext gc) {
        gc.setLineDashes(0);
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(1);

        double x = Math.min(xs1, xs2);
        double y = Math.min(ys1, ys2);
        double width = Math.abs(xs2 - xs1);
        double height = Math.abs(ys2 - ys1);

        gc.strokeRect(x, y, width, height);
    }
}