package vector_editor.vectoreditorjavafx.model;

import javafx.scene.shape.Ellipse;

public class EllipseShape extends DrawableShape {
    private Ellipse ellipse;

    public EllipseShape(double x, double y, double rx, double ry) {
        ellipse = new Ellipse(x, y, rx, ry);
    }

    public Ellipse getShape() {
        return ellipse;
    }

    public void move(double dx, double dy) {
        ellipse.setCenterX(ellipse.getCenterX() + dx);
        ellipse.setCenterY(ellipse.getCenterY() + dy);
    }

    public String toJSON() {
        return String.format(
                "{\"type\":\"ellipse\",\"x\":%f,\"y\":%f,\"rx\":%f,\"ry\":%f,\"color\":\"%s\"}",
                ellipse.getCenterX(), ellipse.getCenterY(),
                ellipse.getRadiusX(), ellipse.getRadiusY(),
                colorToHex()
        );
    }
}
