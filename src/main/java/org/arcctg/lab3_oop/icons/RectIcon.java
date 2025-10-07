package org.arcctg.lab3_oop.icons;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class RectIcon extends Icon {
    public RectIcon() {
        super(16, 16);
    }

    public RectIcon(int width, int height) {
        super(width, height);
    }

    @Override
    protected void draw(GraphicsContext gc) {
        gc.setLineWidth(1.2);

        double x = 2.5;
        double y = 2.5;
        double rectWidth = width - 5.0;
        double rectHeight = height - 5.0;

        gc.strokeRect(x, y, rectWidth, rectHeight);
    }
}