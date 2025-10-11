package org.arcctg.lab3_oop.icons;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class LineIcon extends Icon {

    public LineIcon() {
        super(16, 16);
    }

    public LineIcon(int width, int height) {
        super(width, height);
    }

    @Override
    protected void draw(GraphicsContext gc) {
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(2);

        double y = height / 2.0;

        gc.strokeLine(2, y, width - 2.0, y);
    }
}