module org.example.progettofinale_client {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.progettofinale_client to javafx.fxml;
    exports org.example.progettofinale_client;
}