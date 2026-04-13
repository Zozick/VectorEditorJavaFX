package vector_editor.vectoreditorjavafx.model;

import java.util.ArrayList;
import java.util.List;

public class EditorModel {
    private List<DrawableShape> shapes = new ArrayList<>();
    private DrawableShape selected;

    public void addShape(DrawableShape shape) {
        shapes.add(shape);
    }

    public List<DrawableShape> getShapes() {
        return shapes;
    }

    public void selectShape(double x, double y) {
        selected = null;
        for (DrawableShape s : shapes) {
            s.setSelected(false);
            if (s.contains(x, y)) {
                selected = s;
            }
        }
        if (selected != null) selected.setSelected(true);
    }

    public DrawableShape getSelected() {
        return selected;
    }
}
