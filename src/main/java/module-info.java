module org.example.labb2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.labb2 to javafx.fxml;
    exports org.example.labb2;
}