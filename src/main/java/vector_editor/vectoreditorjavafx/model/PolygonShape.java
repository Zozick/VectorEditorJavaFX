package vector_editor.vectoreditorjavafx.model;

import javafx.scene.shape.Polygon;

public class PolygonShape extends DrawableShape {

    private Polygon polygon;

    public PolygonShape(double x, double y) {
        polygon = new Polygon();
        polygon.getPoints().addAll(x, y);
    }

    public Polygon getShape() {
        return polygon;
    }

    public void addPoint(double x, double y) {
        polygon.getPoints().addAll(x, y);
    }

    public void move(double dx, double dy) {
        for (int i = 0; i < polygon.getPoints().size(); i += 2) {
            polygon.getPoints().set(i, polygon.getPoints().get(i) + dx);
            polygon.getPoints().set(i + 1, polygon.getPoints().get(i + 1) + dy);
        }
    }

    public String toJSON() {
        return "{\"type\":\"polygon\"}";
    }
}
