module Shopping.fxui {
    requires javafx.controls;
    requires javafx.fxml;


    opens shopping to javafx.fxml, javafx.graphics;
}