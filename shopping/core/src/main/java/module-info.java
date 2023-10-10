module shopping.core {
        requires javafx.controls;
        requires javafx.fxml;
        requires java.desktop;
        requires transitive com.fasterxml.jackson.databind;
        requires transitive com.fasterxml.jackson.datatype.guava;
        opens shopping.core to javafx.fxml,javafx.controls, com.fasterxml.jackson.databind;
        exports shopping.core;
        exports shopping.json;
}