package org.example.progettofinale_client.ui.appEntryPoint;

import javafx.application.Application;
import javafx.beans.property.StringProperty;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.progettofinale_client.ui.login.LoginController;
import org.example.progettofinale_client.ui.login.LoginViewModel;


public class ViewManager extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        MainViewModel mainVM = new MainViewModel();
        mainVM.getCurrentScreen().addListener((observable, oldValue, newValue) -> {
            switch (newValue) {
                case Screen.Login -> {
                    try{
                        loginScreen(primaryStage, mainVM.usernameProperty(), new LoginViewModel( () -> { mainVM.setCurrentScreen(Screen.Products); }));
                    } catch (Exception e) {
                         e.printStackTrace();
                    }
                }
                default -> {
                    System.out.println("Screen not implemented yet");
                }
            }
        });
        loginScreen(primaryStage, mainVM.usernameProperty(), new LoginViewModel(() -> { mainVM.setCurrentScreen(Screen.Products); }));
    }

    private void loginScreen(Stage primaryStage, StringProperty username, LoginViewModel loginVM) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(ViewManager.class.getResource("/org/example/progettofinale_client/login-view.fxml"));
        fxmlLoader.setControllerFactory(param -> new LoginController(loginVM,username) );
        Scene scene = new Scene(fxmlLoader.load());
        primaryStage.setMinHeight(600);
        primaryStage.setMinWidth(800);
        primaryStage.setTitle("Login");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

}