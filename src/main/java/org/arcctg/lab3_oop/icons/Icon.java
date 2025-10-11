package org.arcctg.lab3_oop.icons;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import lombok.Getter;

@Getter
public abstract class Icon {

    protected final int width;
    protected final int height;

    protected Icon(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public Canvas createCanvas() {
        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.BLACK);
        draw(gc);

        return canvas;
    }

    protected abstract void draw(GraphicsContext gc);
}