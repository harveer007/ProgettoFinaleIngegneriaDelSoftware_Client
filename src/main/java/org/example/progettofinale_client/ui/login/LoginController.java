package org.example.progettofinale_client.ui.login;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/**
 * Controller class for the login view. It handles user interactions and binds UI components to the LoginViewModel.
**/
public class LoginController {
    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Button loginButton;
    @FXML
    private Label errorLabel;
    private final LoginViewModel loginVM;

    /**
     * Constructs a LoginController with the specified LoginViewModel.
     * @param loginVM the view model for the login view
    **/
    public LoginController(LoginViewModel loginVM) {
        this.loginVM = loginVM;
    }
    /**
     * Initializes the controller by binding UI components to the properties in the LoginViewModel.
     * This method is called automatically after the FXML file has been loaded.
    **/
    @FXML
    public void initialize() {
        usernameField.textProperty().bindBidirectional(loginVM.usernameFieldProperty());
        passwordField.textProperty().bindBidirectional(loginVM.passwordFieldProperty());
        errorLabel.textProperty().bind(loginVM.getLoginUiState().errorMessage());
        errorLabel.visibleProperty().bind(loginVM.getLoginUiState().isErrorVisible());
        errorLabel.managedProperty().bind(loginVM.getLoginUiState().isErrorVisible());
        loginButton.disableProperty().bind(loginVM.getLoginUiState().LoginButtonDisabled());
    }

    /**
     * Handles the login button click event. The business logic for login is handled in the LoginViewModel.
    **/
    @FXML
    protected void onLogin() {
        loginVM.onLogin();
    }
}
