module shopping.shop {

    requires javafx.controls;
    requires javafx.fxml;
    requires org.controlsfx.controls;
    requires net.synedra.validatorfx;
    requires org.kordamp.bootstrapfx.core;

    exports shopping.shop;
    opens shopping.shop to javafx.fxml;
}
