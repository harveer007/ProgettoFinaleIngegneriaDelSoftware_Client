package org.example.progettofinale_client.ui.appEntryPoint;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import org.example.progettofinale_client.network.Network;

public class MainViewModel {
    private final ObjectProperty<Screen> screen = new SimpleObjectProperty<Screen>(Screen.Login);
    private StringProperty username = new SimpleStringProperty();

    public StringProperty usernameProperty() {
        return username;
    }

    public ObjectProperty<Screen> getCurrentScreen() {
        return screen;
    }

    public void setCurrentScreen(Screen screen) {
        this.screen.set(screen);
    }

    public void onLogout() {
        try{
            Network.getInstance().logout();
        } catch (Exception e) {
            setCurrentScreen(Screen.Login);
        }
        username.set(null);
        setCurrentScreen(Screen.Login);
    }

}
