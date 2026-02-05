module com.mycompany.mynotepad {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens com.mycompany.mynotepad to javafx.fxml;
    exports com.mycompany.mynotepad;
}
