package org.example.progettofinale_client.ui.login;

import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.concurrent.Task;
import org.example.progettofinale_client.network.Network;
import org.example.progettofinale_client.network.ServerResponse;
import org.example.progettofinale_client.network.User;

/**
 * ViewModel class for the login view. It manages the state of the login form and handles the login logic.
 * It communicates with the Network class to perform the login operation and updates the UI state accordingly.
**/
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

    /**
     * Constructs a LoginViewModel with the specified onLoginSuccess callback.
     * @param onLoginSuccess a Runnable to be executed when login is successful it changes the current screen to the products screen
    **/
    public LoginViewModel(Runnable onLoginSuccess) {
        this.onLoginSuccess = onLoginSuccess;
    }


    /**
     * Getter for the username field property
     * @return the StringProperty for the username field
    **/
    public StringProperty usernameFieldProperty() {
        return usernameField;
    }

    /**
     * Getter for the password field property
     * @return the StringProperty for the password field
    **/
    public StringProperty passwordFieldProperty() {
        return passwordField;
    }

    /**
     * Getter for the LoginUiState
     * @return the LoginUiState containing the UI state for the login view
    **/
    public LoginUiState getLoginUiState() {
        return loginUiState;
    }

    /**
     * Handles the login action. It disables the login button, shows a loading message, and performs the login operation in a background thread.
     * Upon completion, it updates the UI state based on the success or failure of the login operation.
    **/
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