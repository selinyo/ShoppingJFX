module shop.example.shopping {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires net.synedra.validatorfx;
    requires org.kordamp.bootstrapfx.core;
    requires java.desktop;

    opens shop.example.shopping to javafx.fxml;
    exports shop.example.shopping;
}