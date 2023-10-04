module shopping.core {
        requires javafx.controls;
        requires javafx.fxml;
        requires java.desktop;

        opens shopping.core to javafx.fxml,javafx.controls;
        exports shopping.core;
        exports shopping.json;
}