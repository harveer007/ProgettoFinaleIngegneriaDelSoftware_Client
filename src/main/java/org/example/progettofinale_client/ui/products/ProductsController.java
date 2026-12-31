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

/**
 * Controller for the products view. It interacts with user actions while delegating business logic to the ProductsViewModel.
**/
public class ProductsController {
    @FXML
    private Label titleLabel;
    @FXML
    private Label subTitleLabel;
    @FXML
    private VBox productsVBox;
    @FXML
    private Button refreshButton;

    /**
     * Initializes the controller by loading products when the view is first displayed.
     * it calls {@link #loadProducts()} to fetch and display the products.
    **/
    @FXML
    public void initialize() {
        loadProducts();
    }

    /**
     * Function called when the refresh button is pressed.
     * it calls {@link #loadProducts()} to fetch and display the products again.
    **/
    @FXML
    public void onRefresh() {
        refreshButton.setDisable(true);
        loadProducts();
    }

    private final ProductsViewModel productsVM;

    /**
     * Constructs a ProductsController with the specified ProductsViewModel.
     * @param productsVM the view model that handles business logic for product operations
    **/
    public ProductsController(ProductsViewModel productsVM) {
        this.productsVM = productsVM;
    }

    /**
     * Loads products from the server using {@link ProductsViewModel#loadProducts()} method.
     * It also adds each product to the productsVBox by creating a ProductCardController for each product.
    **/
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
