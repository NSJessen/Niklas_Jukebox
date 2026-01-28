module com.example.jukebox {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;


    opens com.example.jukebox to javafx.fxml;
    exports com.example.jukebox;
}