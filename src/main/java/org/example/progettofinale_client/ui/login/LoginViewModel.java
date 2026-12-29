package org.example.progettofinale_client.ui.login;

import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.concurrent.Task;
import org.example.progettofinale_client.network.Network;
import org.example.progettofinale_client.network.ServerResponse;
import org.example.progettofinale_client.network.User;

public class LoginViewModel {
    private final StringProperty usernameField = new SimpleStringProperty();
    private  final StringProperty passwordField = new SimpleStringProperty();
    private final LoginUiState loginUiState = new LoginUiState(
            new SimpleStringProperty(),
            new SimpleBooleanProperty(false),
            new SimpleBooleanProperty(false),
            new SimpleBooleanProperty(false)
    );
    private final Runnable onLoginSuccess;

    public LoginViewModel(Runnable onLoginSuccess) {
        this.onLoginSuccess = onLoginSuccess;
    }

    public StringProperty usernameFieldProperty() {
        return usernameField;
    }
    public StringProperty passwordFieldProperty() {
        return passwordField;
    }

    public LoginUiState getLoginUiState() {
        return loginUiState;
    }

    public void onLogin() {
        loginUiState.LoginButtonDisabled().set(true);
        loginUiState.errorMessage().set("Loading...");
        loginUiState.isErrorVisible().set(true);
        loginUiState.isErrorManaged().set(true);

        Task<ServerResponse<String>> task = new Task<ServerResponse<String>>() {
            @Override
            protected ServerResponse<String> call() throws Exception {
                return Network.getInstance().login(new User(usernameField.get(), passwordField.get()));
            }
        };
        task.setOnSucceeded(event -> {
            ServerResponse<String> response = task.getValue();
            loginUiState.LoginButtonDisabled().set(false);
            if(response.error() == null) {
                loginUiState.errorMessage().set(response.data());
                onLoginSuccess.run();
            }
            else {
                loginUiState.errorMessage().set(response.error());
            }
        });
        task.setOnFailed(event -> {
            loginUiState.LoginButtonDisabled().set(false);
            loginUiState.errorMessage().set("Error: " + task.getException().getMessage());
        });
        new Thread(task).start();
    }

}