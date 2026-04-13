package vector_editor.vectoreditorjavafx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import vector_editor.vectoreditorjavafx.model.EditorModel;
import vector_editor.vectoreditorjavafx.view.EditorView;
import vector_editor.vectoreditorjavafx.controller.EditorController;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        EditorModel model = new EditorModel();
        EditorView view = new EditorView();
        new EditorController(model, view, stage);

        Scene scene = new Scene(view.getRoot(), 1000, 700);
        stage.setScene(scene);
        stage.setTitle("Vector Editor MVC");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
