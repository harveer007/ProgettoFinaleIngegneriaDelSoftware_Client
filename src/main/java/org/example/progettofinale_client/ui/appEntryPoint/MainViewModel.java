package org.example.progettofinale_client.ui.appEntryPoint;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import org.example.progettofinale_client.network.Network;

/**
 * The MainViewModel class is responsible for managing the current screen of the application.
 * It holds an ObjectProperty of type {@link Screen} that represents the current screen being displayed.
 * It also provides methods to change the current screen and handle logout functionality.
**/
public class MainViewModel {
    /**
     * An ObjectProperty that holds the current screen of the application.
     * This property can be observed for changes, allowing the UI to update accordingly when the current screen changes.
     * It is initialized to {@link Screen#Login} by default and the listner is set up in the {@link ViewManager} class to handle screen changes.
    **/
    private final ObjectProperty<Screen> screen = new SimpleObjectProperty<Screen>(Screen.Login);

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
        setCurrentScreen(Screen.Login);
    }

}
