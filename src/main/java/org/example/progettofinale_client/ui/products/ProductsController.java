package org.example.progettofinale_client.ui.products;

import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import org.example.progettofinale_client.network.Product;
import org.example.progettofinale_client.network.ServerResponse;

import java.util.List;

public class ProductsController {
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
        loadProducts();
    }

    @FXML
    public void onRefresh() {
        refreshButton.setDisable(true);
        loadProducts();
    }

    private final ProductsViewModel productsVM;

    public ProductsController(ProductsViewModel productsVM) {
        this.productsVM = productsVM;
    }

    public void loadProducts() {
        productsVBox.getChildren().clear();
        Task<ServerResponse<List<Product>>> task = new Task<ServerResponse<List<Product>>>() {
            @Override
            protected ServerResponse<List<Product>> call() throws Exception {
                return productsVM.loadProducts();
            }
        };
        task.setOnSucceeded(e -> {
            List<Product> products = task.getValue().data();
            for (Product product : products) {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/progettofinale_client/productCard-view.fxml"));
                loader.setController(new ProductCardController(productsVM::onBuy));
                loader.setControllerFactory(param -> new ProductCardController(productsVM::onBuy));
                try{
                    productsVBox.getChildren().add(loader.load());
                }
                catch ( Exception ex) {
                    ex.printStackTrace();
                }
                ((ProductCardController)loader.getController()).setProduct(product);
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
