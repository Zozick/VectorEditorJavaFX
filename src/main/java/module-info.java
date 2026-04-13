module vector_editor.vectoreditorjavafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens vector_editor.vectoreditorjavafx to javafx.fxml;
    exports vector_editor.vectoreditorjavafx;
}