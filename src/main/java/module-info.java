module org.example.progettofinale_client {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.databind;

    opens org.example.progettofinale_client.network to com.fasterxml.jackson.databind;
    exports org.example.progettofinale_client;
    opens org.example.progettofinale_client to com.fasterxml.jackson.databind, javafx.fxml;
}