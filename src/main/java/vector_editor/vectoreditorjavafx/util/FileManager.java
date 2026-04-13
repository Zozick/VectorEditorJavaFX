package vector_editor.vectoreditorjavafx.util;

import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.layout.Pane;

import vector_editor.vectoreditorjavafx.model.*;

import java.io.*;
import java.util.Scanner;

public class FileManager {

    // ===================== SAVE =====================
    public static void save(EditorModel model, Stage stage) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Drawing");

        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("JSON Files", "*.json")
        );

        File file = fileChooser.showSaveDialog(stage); // ✅ ВАЖНО

        if (file == null) return;

        try (FileWriter writer = new FileWriter(file)) {

            writer.write("[\n");

            for (int i = 0; i < model.getShapes().size(); i++) {
                DrawableShape s = model.getShapes().get(i);
                writer.write(s.toJSON());

                if (i < model.getShapes().size() - 1) {
                    writer.write(",");
                }
                writer.write("\n");
            }

            writer.write("]");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ===================== LOAD =====================
    public static void load(EditorModel model, Pane canvas, Stage stage) {

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open Drawing");

        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("JSON Files", "*.json")
        );

        File file = fileChooser.showOpenDialog(new Stage());

        if (file == null) return;

        try (Scanner scanner = new Scanner(file)) {

            // очистка
            model.getShapes().clear();
            canvas.getChildren().clear();

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();

                if (line.contains("\"type\":\"line\"")) {
                    double x1 = extract(line, "x1");
                    double y1 = extract(line, "y1");
                    double x2 = extract(line, "x2");
                    double y2 = extract(line, "y2");

                    LineShape shape = new LineShape(x1, y1, x2, y2);
                    shape.setColor(parseColor(line));
                    model.addShape(shape);
                    canvas.getChildren().add(shape.getShape());
                }

                if (line.contains("\"type\":\"rect\"")) {
                    double x = extract(line, "x");
                    double y = extract(line, "y");
                    double w = extract(line, "w");
                    double h = extract(line, "h");

                    RectShape shape = new RectShape(x, y, w, h);
                    shape.setColor(parseColor(line));
                    model.addShape(shape);
                    canvas.getChildren().add(shape.getShape());
                }

                if (line.contains("\"type\":\"ellipse\"")) {
                    double x = extract(line, "x");
                    double y = extract(line, "y");
                    double rx = extract(line, "rx");
                    double ry = extract(line, "ry");

                    EllipseShape shape = new EllipseShape(x, y, rx, ry);
                    shape.setColor(parseColor(line));
                    model.addShape(shape);
                    canvas.getChildren().add(shape.getShape());
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===================== JSON PARSER (простой) =====================
    private static double extract(String json, String key) {
        try {
            String[] parts = json.split("\"" + key + "\":");
            String valuePart = parts[1].split("[,}]")[0];
            return Double.parseDouble(valuePart);
        } catch (Exception e) {
            return 0;
        }
    }
    private static javafx.scene.paint.Color parseColor(String json) {
        try {
            String[] parts = json.split("\"color\":\"");
            String hex = parts[1].split("\"")[0];
            return javafx.scene.paint.Color.web(hex);
        } catch (Exception e) {
            return javafx.scene.paint.Color.BLACK;
        }
    }
}