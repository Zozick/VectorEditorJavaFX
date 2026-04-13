package vector_editor.vectoreditorjavafx.model;

import javafx.scene.shape.Line;

public class LineShape extends DrawableShape {
    private Line line;

    public LineShape(double x1, double y1, double x2, double y2) {
        line = new Line(x1, y1, x2, y2);
    }

    public Line getShape() {
        return line;
    }

    public void setColor(javafx.scene.paint.Color color) {
        this.color = color;
        line.setStroke(color);
    }

    public void move(double dx, double dy) {
        line.setStartX(line.getStartX() + dx);
        line.setStartY(line.getStartY() + dy);
        line.setEndX(line.getEndX() + dx);
        line.setEndY(line.getEndY() + dy);
    }

    public String toJSON() {
        return String.format(
                "{\"type\":\"line\",\"x1\":%f,\"y1\":%f,\"x2\":%f,\"y2\":%f,\"color\":\"%s\"}",
                line.getStartX(), line.getStartY(),
                line.getEndX(), line.getEndY(),
                colorToHex()
        );
    }
}
