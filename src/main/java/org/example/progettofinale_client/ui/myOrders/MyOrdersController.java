package org.example.progettofinale_client.ui.myOrders;

import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import org.example.progettofinale_client.network.Product;
import org.example.progettofinale_client.network.ServerResponse;

import java.util.List;

/**
 * Controller for the My Orders view.
 * This class handles the UI interactions and displays user's purchased products, allowing them to return items if desired.
 * It communicates with the MyOrdersViewModel to load purchased products or return products.
**/
public class MyOrdersController {
    @FXML
    private Label titleLabel;
    @FXML
    private Label subTitleLabel;
    @FXML
    private VBox productsVBox;
    @FXML
    private Button refreshButton;

    /**
     * We use the same fxml file we used for the Products screen, so we need to change the title and the subtitle of the screen.
     * It also loads the purchased products.
    **/
    @FXML
    public void initialize() {
        titleLabel.setText("My Orders");
        subTitleLabel.setText("Here you can see all the products you have purchased and return them if you want");
        loadOrders();
    }

    /**
     * This method is called when the user clicks the refresh button
    **/
    @FXML
    public void onRefresh() {
        refreshButton.setDisable(true);
        loadOrders();
    }

    /**
     * ViewModel for the My Orders Screen. It handles the business logic and communicates with the server.
    **/
    private final MyOrdersViewModel ordersVM;

    /**
     * Constructor for the MyOrdersController class.
     * @param ordersVM The ViewModel for the My Orders screen.
    **/
    public MyOrdersController(MyOrdersViewModel ordersVM) {
        this.ordersVM = ordersVM;
    }

    /**
     * Loads the purchased products from the server and displays them in the UI.
     * It inserts every purchased product into the VBox as a card, using {@link MyOrdersCardController} to handle the UI for each product.
    **/
    public void loadOrders() {
        productsVBox.getChildren().clear();
        Task<ServerResponse<List<Product>>> task = new Task<ServerResponse<List<Product>>>() {
            @Override
            protected ServerResponse<List<Product>> call() throws Exception {
                return ordersVM.loadOrders();
            }
        };
        task.setOnSucceeded(e -> {
            List<Product> products = task.getValue().data();
            for (Product product : products) {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/progettofinale_client/productCard-view.fxml"));
                loader.setController(new MyOrdersCardController(ordersVM::onReturn));
                loader.setControllerFactory(param -> new MyOrdersCardController(ordersVM::onReturn));
                try{
                    productsVBox.getChildren().add(loader.load());
                }
                catch ( Exception ex) {
                    ex.printStackTrace();
                }
                ((MyOrdersCardController)loader.getController()).setProduct(product);
            }
            refreshButton.setDisable(false);
        });
        task.setOnFailed(e -> {
            System.out.println(task.getException().getMessage());
            refreshButton.setDisable(false);
        });
        new Thread(task).start();
    }
}
