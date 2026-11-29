module com.example.tercerexamen {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.tercerexamen to javafx.fxml;
    exports com.example.tercerexamen;
}