module com.example.manga {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;
    requires javafx.media;

    opens com.example.manga to javafx.fxml;
    exports com.example.manga;
}