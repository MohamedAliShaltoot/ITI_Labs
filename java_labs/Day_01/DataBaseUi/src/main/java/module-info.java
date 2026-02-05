module com.mycompany.databaseui {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;
    requires java.sql;
    requires derbyclient;

    opens com.mycompany.databaseui to javafx.fxml;
    exports com.mycompany.databaseui;
}
