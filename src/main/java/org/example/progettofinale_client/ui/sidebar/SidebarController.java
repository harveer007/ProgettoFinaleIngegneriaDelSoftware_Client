package org.example.progettofinale_client.ui.sidebar;

import javafx.fxml.FXML;
import org.example.progettofinale_client.ui.appEntryPoint.Screen;

import java.util.function.Consumer;

/**
 * Controller for the sidebar UI component.
 * This class handles user interactions with the sidebar, allowing navigation between different screens.
**/
public class SidebarController {

    /**
     * This is used to navigate between different screens in the application.
    **/
    private final Consumer<Screen> setScreen;

    /**
     * Constructor for SidebarController.
     * @param setScreen a one parameter function that takes a {@link Screen} and navigates to that screen.
    **/
    public SidebarController(Consumer<Screen> setScreen) {
        this.setScreen = setScreen;
    }

    /**
     * Navigates to the products screen when clicked on the products button.
    **/
    @FXML
    public void onProducts() {
        setScreen.accept(Screen.Products);
    }

    /**
     * Navigates to the add product screen when clicked on the add product button.
    **/
    @FXML
    public void onAddProduct() {
        setScreen.accept(Screen.AddProduct);
    }

    /**
     * Navigates to the My orders screen when clicked on the My orders button.
    **/
    @FXML
    public void onMyOrders() {
        setScreen.accept(Screen.MyOrders);
    }

    /**
     * Logs out the user
    **/
    @FXML
    public void onLogout() {
        setScreen.accept(Screen.Logout);
    }
}
