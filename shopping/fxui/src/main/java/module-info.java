module shopping.fxui {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;
    requires shopping.core;
    requires shopping.fxutil;

    opens shopping to javafx.fxml, javafx.graphics,javafx.base;

}