package org.example.progettofinale_client;

import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.example.progettofinale_client.network.Network;
import org.example.progettofinale_client.network.Product;
import org.example.progettofinale_client.network.ServerResponse;

import java.util.List;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Loading...");
        Task<String> task = new Task<>() {
            @Override
            protected String call() throws Exception {
                ServerResponse<List<Product>> response = Network.getInstance().getProducts();
                return new ObjectMapper().writeValueAsString(response);
            }
        };
        task.setOnSucceeded(e -> {
            welcomeText.setText(task.getValue());
        });
        task.setOnFailed(e -> {
            welcomeText.setText("Error: " + task.getException().getMessage());
        });
        new Thread(task).start();
    }
}