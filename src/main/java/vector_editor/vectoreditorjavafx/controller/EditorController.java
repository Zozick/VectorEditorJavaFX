package vector_editor.vectoreditorjavafx.controller;

import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import vector_editor.vectoreditorjavafx.model.*;
import vector_editor.vectoreditorjavafx.view.EditorView;
import vector_editor.vectoreditorjavafx.util.FileManager;
import vector_editor.vectoreditorjavafx.util.SVGExporter;

public class EditorController {

    private javafx.scene.paint.Color currentColor;
    private EditorModel model;
    private EditorView view;
    private Stage stage;
    private ResizeHandle[] handles = new ResizeHandle[4];
    private DrawableShape resizingShape = null;
    private String mode = "IDLE";
    private ResizeHandle activeHandle = null;

    private double startX, startY;

    private String tool = "LINE"; // текущий инструмент
    private DrawableShape currentShape = null;
    private void clearCanvas() {
        model.getShapes().clear();              // очистка модели
        view.getCanvas().getChildren().clear(); // очистка экрана
        model.selectShape(-1, -1);              // сброс выделения
        currentShape = null;                    // сброс текущей фигуры
    }
    private void showHandles(DrawableShape shape) {

        hideHandles();

        javafx.scene.shape.Shape s = shape.getShape();

        double x = 0, y = 0, w = 0, h = 0;

        if (s instanceof javafx.scene.shape.Rectangle r) {
            x = r.getX();
            y = r.getY();
            w = r.getWidth();
            h = r.getHeight();
        }
        else if (s instanceof javafx.scene.shape.Ellipse e) {
            x = e.getCenterX() - e.getRadiusX();
            y = e.getCenterY() - e.getRadiusY();
            w = e.getRadiusX() * 2;
            h = e.getRadiusY() * 2;
        }

        handles[0] = new ResizeHandle(x, y);
        handles[1] = new ResizeHandle(x + w, y);
        handles[2] = new ResizeHandle(x, y + h);
        handles[3] = new ResizeHandle(x + w, y + h);

        for (ResizeHandle hnd : handles) {
            view.getCanvas().getChildren().add(hnd.getNode());
        }
    }

    private void hideHandles() {
        if (handles[0] == null) return;

        for (ResizeHandle h : handles) {
            view.getCanvas().getChildren().remove(h.getNode());
        }

        handles = new ResizeHandle[4];
    }

    public EditorController(EditorModel model, EditorView view, Stage stage) {
        this.model = model;
        this.view = view;
        this.stage = stage;

        initHandlers();
    }

    private void initHandlers() {

        // выбор цвета
        currentColor = view.colorPicker.getValue();
        view.colorPicker.setOnAction(e -> {
            currentColor = view.colorPicker.getValue();

            if ( model.getSelected() != null) {
                model.getSelected().setColor(currentColor);
            }
        });

        if (currentShape != null) {
            currentShape.setColor(currentColor);
            model.addShape(currentShape);
            model.selectShape(-1, -1);
            view.getCanvas().getChildren().add(currentShape.getShape());
        }

        // выбор инструмента
        view.lineBtn.setOnAction(e -> tool = "LINE");
        view.rectBtn.setOnAction(e -> tool = "RECT");
        view.ellipseBtn.setOnAction(e -> tool = "ELLIPSE");
        view.triangleBtn.setOnAction(e -> tool = "TRIANGLE");
        view.polygonBtn.setOnAction(e -> tool = "POLYGON");
        view.clearBtn.setOnAction(e -> clearCanvas());

        // мышь
        view.getCanvas().setOnMousePressed(this::onMousePressed);
        view.getCanvas().setOnMouseDragged(this::onMouseDragged);
        view.getCanvas().setOnMouseReleased(e -> onMouseReleased());

        // удаление
        view.deleteBtn.setOnAction(e -> deleteSelected());
        view.getRoot().setOnKeyPressed(e -> {
            switch (e.getCode()) {
                case DELETE -> deleteSelected();
            }
        });
        view.getRoot().setFocusTraversable(true);
        view.getRoot().requestFocus();


        // файлы
        view.saveBtn.setOnAction(e -> {
            Stage stage = (Stage) view.getCanvas().getScene().getWindow();
            FileManager.save(model, stage);
        });
        view.loadBtn.setOnAction(e -> FileManager.load(model, view.getCanvas(), stage));
        view.svgBtn.setOnAction(e -> SVGExporter.export(model, stage));
    }


    // ===================== MOUSE EVENTS =====================

    private void onMousePressed(MouseEvent e) {

        startX = e.getX();
        startY = e.getY();

        // 🔥 проверка resize
        if (handles != null && handles[0] != null) {
            for (ResizeHandle h : handles) {
                if (h.getNode().contains(startX, startY)) {
                    mode = "RESIZE";
                    activeHandle = h;
                    return;
                }
            }
        }

        // 🔥 выбор фигуры
        model.selectShape(startX, startY);

        if (model.getSelected() != null) {
            mode = "MOVE";
            showHandles(model.getSelected());
            return;
        }

        // 🔥 рисование
        mode = "DRAW";
        hideHandles();

        switch (tool) {

            case "RECT":
                currentShape = new RectShape(startX, startY, 0, 0);
                break;

            case "ELLIPSE":
                currentShape = new EllipseShape(startX, startY, 0, 0);
                break;

            case "TRIANGLE":
                currentShape = new TriangleShape(startX, startY);
                break;

            case "LINE":
                currentShape = new LineShape(startX, startY, startX, startY);
                break;
        }

        if (currentShape != null) {
            currentShape.setColor(currentColor);
            model.addShape(currentShape);
            view.getCanvas().getChildren().add(currentShape.getShape());
        }
    }

    private void onMouseDragged(MouseEvent e) {

        double x = e.getX();
        double y = e.getY();

        DrawableShape selected = model.getSelected();

        // 🔥 RESIZE
        if (mode.equals("RESIZE") && selected != null) {
            showHandles(selected);
            return;
        }

        // 🔥 MOVE (ТОЛЬКО ЕСЛИ mode MOVE)
        if (mode.equals("MOVE") && selected != null) {

            selected.move(x - startX, y - startY);

            startX = x;
            startY = y;

            showHandles(selected);
            return;
        }

        // 🔥 DRAW (ТОЛЬКО если DRAW)
        if (mode.equals("DRAW") && currentShape != null) {

            if (currentShape instanceof LineShape line) {
                line.getShape().setEndX(x);
                line.getShape().setEndY(y);
            }

            else if (currentShape instanceof RectShape rect) {
                rect.getShape().setX(Math.min(startX, x));
                rect.getShape().setY(Math.min(startY, y));
                rect.getShape().setWidth(Math.abs(x - startX));
                rect.getShape().setHeight(Math.abs(y - startY));
            }

            else if (currentShape instanceof EllipseShape el) {
                el.getShape().setCenterX((startX + x) / 2);
                el.getShape().setCenterY((startY + y) / 2);
                el.getShape().setRadiusX(Math.abs(x - startX) / 2);
                el.getShape().setRadiusY(Math.abs(y - startY) / 2);
            }

            else if (currentShape instanceof TriangleShape tri) {
                tri.update(x, y);
            }
        }
    }

    private void deleteSelected() {

        DrawableShape selected = model.getSelected();

        if (selected == null) return;

        // удалить из модели
        model.getShapes().remove(selected);

        // удалить с экрана
        view.getCanvas().getChildren().remove(selected.getShape());

        // убрать handles
        hideHandles();

        // сбросить выбор
        model.selectShape(-1, -1);
    }

    private void onMouseReleased() {
        // завершили рисование
        mode = "IDLE";
        activeHandle =  null;
        currentShape = null;
    }
}