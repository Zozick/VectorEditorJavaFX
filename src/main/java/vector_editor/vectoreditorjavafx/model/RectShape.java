package vector_editor.vectoreditorjavafx.model;

import javafx.scene.shape.Rectangle;

public class RectShape extends DrawableShape {
    private Rectangle rect;

    public RectShape(double x, double y, double w, double h) {
        rect = new Rectangle(x, y, w, h);
    }

    public Rectangle getShape() {
        return rect;
    }

    public void move(double dx, double dy) {
        rect.setX(rect.getX() + dx);
        rect.setY(rect.getY() + dy);
    }

    public String toJSON() {
        return String.format(
                "{\"type\":\"rect\",\"x\":%f,\"y\":%f,\"w\":%f,\"h\":%f,\"color\":\"%s\"}",
                rect.getX(), rect.getY(),
                rect.getWidth(), rect.getHeight(),
                colorToHex()
        );
    }
}