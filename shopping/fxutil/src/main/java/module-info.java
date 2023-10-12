module shopping.fxutil {
    requires javafx.base;
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires shopping.core;

    requires transitive com.fasterxml.jackson.databind;

    opens shopping.util to javafx.fxml,javafx.controls;
    exports shopping.util;

}