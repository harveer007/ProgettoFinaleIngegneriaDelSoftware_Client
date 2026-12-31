package org.example.progettofinale_client.ui.appEntryPoint;

import javafx.application.Application;
import javafx.beans.property.StringProperty;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import org.example.progettofinale_client.ui.addProduct.AddProductController;
import org.example.progettofinale_client.ui.addProduct.AddProductViewModel;
import org.example.progettofinale_client.ui.login.LoginController;
import org.example.progettofinale_client.ui.login.LoginViewModel;
import org.example.progettofinale_client.ui.myOrders.MyOrdersController;
import org.example.progettofinale_client.ui.myOrders.MyOrdersViewModel;
import org.example.progettofinale_client.ui.products.ProductsController;
import org.example.progettofinale_client.ui.products.ProductsViewModel;
import org.example.progettofinale_client.ui.sidebar.SidebarController;

import java.io.IOException;
import java.util.function.Consumer;


/**
 * The ViewManager class is responsible for managing the different screens of the application.
 * It loads the appropriate FXML files and sets up the UI components for each screen.
**/
public class ViewManager extends Application {
    @Override
    public void start(Stage primaryStage) throws IOException {
        MainViewModel mainVM = new MainViewModel();
        mainVM.getCurrentScreen().addListener((observable, oldValue, newValue) -> {
            switch (newValue) {
                case Screen.Login -> {
                    try{
                        loginScreen(primaryStage, new LoginViewModel( () -> { mainVM.setCurrentScreen(Screen.Products); }));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                case Screen.Products -> {
                    try{
                        productsScreen(primaryStage, mainVM::setCurrentScreen, new ProductsViewModel());
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                case Screen.MyOrders -> {
                    try{
                        myOrdersScreen(primaryStage, mainVM::setCurrentScreen, new MyOrdersViewModel());
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                case Screen.Logout -> {
                    mainVM.onLogout();
                }
                case Screen.AddProduct -> {
                    try{
                        addProductScreen(primaryStage, mainVM::setCurrentScreen, new AddProductViewModel());
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                default -> {
                    System.out.println("Screen not implemented yet");
                }
            }
        });

        primaryStage.setScene(new Scene(new BorderPane(), 800, 600));
        primaryStage.setMinHeight(600);
        primaryStage.setMinWidth(800);
        primaryStage.show();
        loginScreen(primaryStage, new LoginViewModel(() -> { mainVM.setCurrentScreen(Screen.Products); }));
    }

    /**
     * Loads the login screen into the primary stage.
     * @param primaryStage the main stage of the application
     * @param loginVM the ViewModel for the login screen
     * @throws IOException if the FXML file cannot be loaded
    **/
    private void loginScreen(Stage primaryStage, LoginViewModel loginVM) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(ViewManager.class.getResource("/org/example/progettofinale_client/login-view.fxml"));
        fxmlLoader.setControllerFactory(param -> new LoginController(loginVM) );
        BorderPane root = (BorderPane) primaryStage.getScene().getRoot();
        root.setLeft(null);
        root.setCenter(fxmlLoader.load());
        root.setTop(null);
        root.setBottom(null);
        root.setRight(null);
        primaryStage.setTitle("Login");
    }

    /**
     * Loads the products screen into the primary stage.
     * @param primaryStage the main stage of the application
     * @param setScreen a function to change the current screen to one of the {@link Screen} enum values
     * @param ProductsVM the ViewModel for the products screen
     * @throws IOException if the FXML file cannot be loaded
    **/
    private void productsScreen(Stage primaryStage, Consumer<Screen> setScreen, ProductsViewModel ProductsVM) throws IOException {
        FXMLLoader sidebarLoader = new FXMLLoader(ViewManager.class.getResource("/org/example/progettofinale_client/sidebar-view.fxml"));
        FXMLLoader centerLoader = new FXMLLoader(ViewManager.class.getResource("/org/example/progettofinale_client/products-view.fxml"));
        centerLoader.setController(new ProductsController(ProductsVM));
        sidebarLoader.setControllerFactory(param -> new SidebarController(setScreen));
        centerLoader.setControllerFactory(param -> new ProductsController(ProductsVM));
        BorderPane root = (BorderPane) primaryStage.getScene().getRoot();
        root.setLeft(sidebarLoader.load());
        root.setCenter(centerLoader.load());
        root.setTop(null);
        root.setBottom(null);
        root.setRight(null);
        primaryStage.setTitle("Products");
    }

    /**
     * Loads the my orders screen into the primary stage.
     * @param primaryStage the main stage of the application
     * @param setScreen a function to change the current screen to one of the {@link Screen} enum values
     * @param ordersVM the ViewModel for the my orders screen
     * @throws IOException if the FXML file cannot be loaded
    **/
    private void myOrdersScreen(Stage primaryStage, Consumer<Screen> setScreen, MyOrdersViewModel ordersVM) throws IOException {
        FXMLLoader sidebarLoader = new FXMLLoader(ViewManager.class.getResource("/org/example/progettofinale_client/sidebar-view.fxml"));
        FXMLLoader centerLoader = new FXMLLoader(ViewManager.class.getResource("/org/example/progettofinale_client/products-view.fxml"));
        centerLoader.setController(new MyOrdersController(ordersVM));
        sidebarLoader.setControllerFactory(param -> new SidebarController(setScreen));
        centerLoader.setControllerFactory(param -> new MyOrdersController(ordersVM));
        BorderPane root = (BorderPane) primaryStage.getScene().getRoot();
        root.setLeft(sidebarLoader.load());
        root.setCenter(centerLoader.load());
        root.setTop(null);
        root.setBottom(null);
        root.setRight(null);
        primaryStage.setTitle("My Orders");
    }

    /**
     * Loads the add product screen into the primary stage.
     * @param primaryStage the main stage of the application
     * @param setScreen a function to change the current screen to one of the {@link Screen} enum values
     * @param addProductVM the ViewModel for the add product screen
     * @throws IOException if the FXML file cannot be loaded
     **/
    private void addProductScreen(Stage primaryStage, Consumer<Screen> setScreen, AddProductViewModel addProductVM) throws IOException {
        FXMLLoader sidebarLoader = new FXMLLoader(ViewManager.class.getResource("/org/example/progettofinale_client/sidebar-view.fxml"));
        FXMLLoader centerLoader = new FXMLLoader(ViewManager.class.getResource("/org/example/progettofinale_client/addProduct-view.fxml"));
        centerLoader.setController(new AddProductController(addProductVM));
        sidebarLoader.setControllerFactory(param -> new SidebarController(setScreen));
        centerLoader.setControllerFactory(param -> new AddProductController(addProductVM));
        BorderPane root = (BorderPane) primaryStage.getScene().getRoot();
        root.setLeft(sidebarLoader.load());
        root.setCenter(centerLoader.load());
        root.setTop(null);
        root.setBottom(null);
        root.setRight(null);
        primaryStage.setTitle("Add Product");
    }

}