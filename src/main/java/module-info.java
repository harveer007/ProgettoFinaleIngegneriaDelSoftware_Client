module org.example.progettofinale_client {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.databind;
    requires java.desktop;

    opens org.example.progettofinale_client.network to com.fasterxml.jackson.databind;
    opens org.example.progettofinale_client to com.fasterxml.jackson.databind, javafx.fxml;

    exports org.example.progettofinale_client;
    exports org.example.progettofinale_client.network;
    exports org.example.progettofinale_client.ui.appEntryPoint;
    opens org.example.progettofinale_client.ui.appEntryPoint to com.fasterxml.jackson.databind, javafx.fxml;
    exports org.example.progettofinale_client.ui.login;
    opens org.example.progettofinale_client.ui.login to com.fasterxml.jackson.databind, javafx.fxml;
    exports org.example.progettofinale_client.ui.sidebar;
    opens org.example.progettofinale_client.ui.sidebar to com.fasterxml.jackson.databind, javafx.fxml;
    exports org.example.progettofinale_client.ui.products;
    opens org.example.progettofinale_client.ui.products to com.fasterxml.jackson.databind, javafx.fxml;
    exports org.example.progettofinale_client.ui.myOrders;
    opens org.example.progettofinale_client.ui.myOrders to com.fasterxml.jackson.databind, javafx.fxml;
    exports org.example.progettofinale_client.ui.addProduct;
    opens org.example.progettofinale_client.ui.addProduct to com.fasterxml.jackson.databind, javafx.fxml;
}