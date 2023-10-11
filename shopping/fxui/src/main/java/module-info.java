module Shopping.fxui {
    requires javafx.controls;
    requires javafx.fxml;
    requires shopping.core;
    requires shopping.fxutil;
    opens shopping to javafx.fxml, javafx.graphics;

}