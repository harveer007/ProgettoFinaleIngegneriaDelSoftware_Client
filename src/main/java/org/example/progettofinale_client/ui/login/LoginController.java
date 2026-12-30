package org.example.progettofinale_client.ui.login;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;


public class LoginController {
    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Button loginButton;
    @FXML
    private Label errorLabel;
    private LoginViewModel loginVM;
    private StringProperty username = new SimpleStringProperty();

    public LoginController(LoginViewModel loginVM, StringProperty username) {
        this.loginVM = loginVM;
        this.username = username;
    }
    @FXML
    public void initialize() {
        usernameField.textProperty().bindBidirectional(loginVM.usernameFieldProperty());
        passwordField.textProperty().bindBidirectional(loginVM.passwordFieldProperty());
        errorLabel.textProperty().bind(loginVM.getLoginUiState().errorMessage());
        errorLabel.visibleProperty().bind(loginVM.getLoginUiState().isErrorVisible());
        errorLabel.managedProperty().bind(loginVM.getLoginUiState().isErrorVisible());
        loginButton.disableProperty().bind(loginVM.getLoginUiState().LoginButtonDisabled());
    }

    @FXML
    protected void onLogin() {
        loginVM.onLogin();
    }
}
