package vector_editor.vectoreditorjavafx.util;

import javafx.stage.Stage;
import vector_editor.vectoreditorjavafx.model.*;

import java.io.FileWriter;

public class SVGExporter {

    public static void export(EditorModel model, Stage stage) {
        try (FileWriter writer = new FileWriter("drawing.svg")) {
            writer.write("<svg xmlns='http://www.w3.org/2000/svg'>\n");

            for (DrawableShape s : model.getShapes()) {
                if (s instanceof LineShape l) {
                    var line = l.getShape();
                    writer.write(String.format(
                            "<line x1='%f' y1='%f' x2='%f' y2='%f' stroke='black'/>\n",
                            line.getStartX(), line.getStartY(),
                            line.getEndX(), line.getEndY()
                    ));
                }
            }

            writer.write("</svg>");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}