package org.arcctg.lab3_oop.icons;

import javafx.scene.canvas.GraphicsContext;

public class PointIcon extends Icon {

    public PointIcon() {
        super(16, 16);
    }

    public PointIcon(int width, int height) {
        super(width, height);
    }

    @Override
    protected void draw(GraphicsContext gc) {
        double centerX = width / 2.0 - 2;
        double centerY = height / 2.0 - 2;

        gc.fillOval(centerX, centerY, 4, 4);
    }
}