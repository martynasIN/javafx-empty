module com.benediktas.demojavafxproject {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.benediktas.demojavafxproject to javafx.fxml;
    exports com.benediktas.demojavafxproject;
}