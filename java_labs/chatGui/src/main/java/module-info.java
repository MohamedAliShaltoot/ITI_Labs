module com.mycompany.chatgui {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens com.mycompany.chatgui to javafx.fxml;
    exports com.mycompany.chatgui;
}
