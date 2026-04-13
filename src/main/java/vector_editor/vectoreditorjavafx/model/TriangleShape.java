package vector_editor.vectoreditorjavafx.model;

import javafx.scene.shape.Polygon;

public class TriangleShape extends DrawableShape {

    private Polygon triangle;
    private double startX, startY;

    public TriangleShape(double x, double y) {
        this.startX = x;
        this.startY = y;

        triangle = new Polygon();

        // начальные точки (одна точка)
        triangle.getPoints().addAll(
                x, y,
                x, y,
                x, y
        );
    }

    @Override
    public Polygon getShape() {
        return triangle;
    }

    // 🔥 вызывается при каждом движении мыши
    public void update(double currentX, double currentY) {

        double x1 = startX;
        double y1 = startY;

        double x2 = currentX;
        double y2 = currentY;

        double midX = (x1 + x2) / 2;

        triangle.getPoints().setAll(
                midX, y1,   // верхняя вершина
                x1, y2,     // левая нижняя
                x2, y2      // правая нижняя
        );
    }

    @Override
    public void move(double dx, double dy) {
        for (int i = 0; i < triangle.getPoints().size(); i += 2) {
            triangle.getPoints().set(i, triangle.getPoints().get(i) + dx);
            triangle.getPoints().set(i + 1, triangle.getPoints().get(i + 1) + dy);
        }

        startX += dx;
        startY += dy;
    }

    @Override
    public String toJSON() {
        return "{\"type\":\"triangle\":\"color\":}";
    }
}