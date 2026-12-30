package org.example.progettofinale_client.ui.products;

import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.VBox;
import org.example.progettofinale_client.network.Network;
import org.example.progettofinale_client.network.Product;
import org.example.progettofinale_client.network.ServerResponse;
import org.example.progettofinale_client.ui.appEntryPoint.ViewManager;

import java.util.List;

public class ProductsController {
    @FXML
    private VBox productsVBox;

    @FXML
    public void initialize() {
        loadProducts();
    }

    private ProductsViewModel productsVM;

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
                loader.setController(new ProductCardController());
                try{
                    productsVBox.getChildren().add(loader.load());
                }
                catch ( Exception ex) {
                    ex.printStackTrace();
                }
                ((ProductCardController)loader.getController()).setProduct(product);
            }
        });
        task.setOnFailed(e -> {
            System.out.println(task.getException().getMessage());
        });
        new Thread(task).start();
    }
}
