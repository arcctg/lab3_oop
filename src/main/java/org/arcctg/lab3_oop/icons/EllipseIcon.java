package org.arcctg.lab3_oop.icons;

import javafx.scene.canvas.GraphicsContext;

public class EllipseIcon extends Icon {

    public EllipseIcon() {
        super(16, 16);
    }

    public EllipseIcon(int width, int height) {
        super(width, height);
    }

    @Override
    protected void draw(GraphicsContext gc) {
        gc.setLineWidth(1.2);

        double x = 2;
        double y = 3;
        double ellipseWidth = width - 4.0;
        double ellipseHeight = height - 6.0;

        gc.strokeOval(x, y, ellipseWidth, ellipseHeight);
    }
}