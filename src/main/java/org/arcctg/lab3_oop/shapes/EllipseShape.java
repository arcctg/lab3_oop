package org.arcctg.lab3_oop.shapes;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class EllipseShape extends Shape {

    @Override
    public void show(GraphicsContext gc) {
        double radiusX = Math.abs(xs2 - xs1);
        double radiusY = Math.abs(ys2 - ys1);
        double x = xs1 - radiusX;
        double y = ys1 - radiusY;
        double width = radiusX * 2;
        double height = radiusY * 2;

        gc.setFill(Color.rgb(192, 192, 192));
        gc.fillOval(x, y, width, height);

        gc.setLineDashes(0);
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(1);
        gc.strokeOval(x, y, width, height);
    }
}