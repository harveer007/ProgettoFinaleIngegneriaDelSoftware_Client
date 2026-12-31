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

public class MyOrdersController {
    @FXML
    private Label titleLabel;
    @FXML
    private Label subTitleLabel;
    @FXML
    private VBox productsVBox;
    @FXML
    private Button refreshButton;

    @FXML
    public void initialize() {
        titleLabel.setText("My Orders");
        subTitleLabel.setText("Here you can see all the products you have purchased and return them if you want");
        loadOrders();
    }

    @FXML
    public void onRefresh() {
        refreshButton.setDisable(true);
        loadOrders();
    }

    private final MyOrdersViewModel ordersVM;

    public MyOrdersController(MyOrdersViewModel ordersVM) {
        this.ordersVM = ordersVM;
    }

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
