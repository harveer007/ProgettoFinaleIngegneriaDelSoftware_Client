package org.example.progettofinale_client;

import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import org.example.progettofinale_client.network.Network;
import org.example.progettofinale_client.network.ServerResponse;
import org.example.progettofinale_client.network.User;


public class LoginController {
    @FXML
    private TextField usernameField;
    @FXML
    private TextField passwordField;
    @FXML
    private Button loginButton;


    @FXML
    protected void onLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();
        loginButton.setDisable(true);
        loginButton.setText("Loading...");
        Task<ServerResponse<String>> task = new Task<>() {
            @Override
            protected ServerResponse<String> call() throws Exception {
                return Network.getInstance().login(new User(username, password));
            }
        };
        task.setOnSucceeded(event -> {
            ServerResponse<String> response = task.getValue();
            if(response.error() == null){
                loginButton.setText("Success!");
            } else {
                loginButton.setText("Error: " + response.error());
            }
            loginButton.setDisable(false);
        });
        task.setOnFailed(event -> {
            loginButton.setText("Error: Failed to connect to the server.");
            loginButton.setDisable(false);
        });
        new Thread(task).start();
    }
}
