package vector_editor.vectoreditorjavafx.model;

import javafx.scene.shape.Rectangle;

public class ResizeHandle {

    private Rectangle node;

    public ResizeHandle(double x, double y) {
        node = new Rectangle(x, y, 8, 8);
        node.setFill(javafx.scene.paint.Color.WHITE);
        node.setStroke(javafx.scene.paint.Color.BLACK);

    }

    public Rectangle getNode() {
        return node;
    }

    public void setPosition(double x, double y) {
        node.setX(x);
        node.setY(y);
    }


}
