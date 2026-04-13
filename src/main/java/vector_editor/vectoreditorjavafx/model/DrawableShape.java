package vector_editor.vectoreditorjavafx.model;

import javafx.scene.shape.Shape;

public abstract class DrawableShape {
    protected boolean selected = false;
    protected javafx.scene.paint.Color color = javafx.scene.paint.Color.BLACK;

    private static final double NORMAL_STROKE = 1.5;
    private static final double SELECTED_STROKE = 3.5;

    protected boolean resizing = false;

    public boolean isResizing() {
        return resizing;
    }

    public void setResizing(boolean value) {
        this.resizing = value;
    }


    public abstract Shape getShape();
    public abstract void move(double dx, double dy);
    public abstract String toJSON();

    public void setSelected(boolean value) {
        selected = value;

        var shape = getShape();

        if (value) {
            shape.setStroke(javafx.scene.paint.Color.BLACK); // 🔥 выделение
            shape.setStrokeWidth(SELECTED_STROKE);
        } else {
            shape.setStroke(color); // возвращаем цвет
            shape.setStrokeWidth(NORMAL_STROKE);
        }
    }

    public boolean contains(double x, double y) {
        return getShape().contains(x, y);
    }


    protected String colorToHex() {
        return String.format("#%02X%02X%02X", (int)(color.getRed() * 255),  (int)(color.getGreen() * 255),  (int)(color.getBlue() * 255));
    }

    public void setColor(javafx.scene.paint.Color color) {
        this.color = color;

        var shape = getShape();

        shape.setFill(color.deriveColor(0, 1, 1, 0.3));
        shape.setStroke(color);

        if (shape instanceof javafx.scene.shape.Shape) {
            ((javafx.scene.shape.Shape) shape).setFill(color);
        }
    }

    public void applyColor() {
        var shape = getShape();

        shape.setStroke(color);
        shape.setFill(color.deriveColor(0, 1, 1, 0.4)); // лёгкая прозрачность
    }

    public javafx.scene.paint.Color getColor() {
        return color;
    }
}
