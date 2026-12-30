package org.example.progettofinale_client.ui.sidebar;

import javafx.fxml.FXML;
import org.example.progettofinale_client.ui.appEntryPoint.Screen;

import java.util.function.Consumer;

public class SidebarController {

    private Consumer<Screen> setScreen;

    public SidebarController(Consumer<Screen> setScreen) {
        this.setScreen = setScreen;
    }

    @FXML
    public void onProducts() {
        setScreen.accept(Screen.Products);
    }

    @FXML
    public void onAddProduct() {
        setScreen.accept(Screen.AddProduct);
    }

    @FXML
    public void onMyOrders() {
        setScreen.accept(Screen.MyOrders);
    }
    @FXML
    public void onLogout() {
        setScreen.accept(Screen.Logout);
    }
}
