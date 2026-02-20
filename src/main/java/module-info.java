module com.example.dims_project_1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.naming;
    requires javafx.graphics;

    opens com.example.dims_project_1.controller to javafx.fxml;
    opens com.example.dims_project_1 to javafx.fxml;
    exports com.example.dims_project_1;
}