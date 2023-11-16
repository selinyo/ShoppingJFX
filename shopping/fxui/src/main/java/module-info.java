module shopping.fxui {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;
    requires transitive shopping.core;
    requires transitive shopping.fxutil;
    requires com.fasterxml.jackson.databind;

    requires java.net.http;

    opens shopping.ui to javafx.fxml, javafx.graphics,javafx.base;
	exports shopping.ui;

}