module com.example.tercerparcial {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;
    exports com.example.tercerparcial;
    opens com.example.tercerparcial to javafx.fxml, javafx.graphics;
}