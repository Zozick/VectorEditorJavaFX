package vector_editor.vectoreditorjavafx.view;

import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.control.ToolBar;
import javafx.scene.control.Button;
import javafx.scene.control.ColorPicker;

public class EditorView {
    private BorderPane root = new BorderPane();
    private Pane canvas = new Pane();

    public ColorPicker colorPicker = new ColorPicker();
    public Button lineBtn = new Button("Line");
    public Button rectBtn = new Button("Rectangle");
    public Button ellipseBtn = new Button("Ellipse");
    public Button triangleBtn = new Button("Triangle");
    public Button polygonBtn = new Button("Polygon");
    public Button clearBtn = new Button("Clear");
    public Button deleteBtn = new Button("Delete");
    public Button saveBtn = new Button("Save");
    public Button loadBtn = new Button("Load");
    public Button svgBtn = new Button("Export SVG");

    public EditorView() {
        ToolBar toolbar = new ToolBar(
                lineBtn, rectBtn, ellipseBtn, triangleBtn, polygonBtn, clearBtn, deleteBtn,
                colorPicker,
                saveBtn, loadBtn, svgBtn
        );

        root.setTop(toolbar);
        root.setCenter(canvas);
    }

    public Pane getCanvas() {
        return canvas;
    }

    public BorderPane getRoot() {
        return root;
    }
}
