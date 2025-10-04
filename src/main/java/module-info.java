module com.example.transitionexample {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.transitionexample to javafx.fxml;
    exports com.example.transitionexample;
}