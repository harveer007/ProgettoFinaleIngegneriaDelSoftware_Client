package org.example.progettofinale_client.ui.products;

import javafx.concurrent.Task;
import org.example.progettofinale_client.network.Network;
import org.example.progettofinale_client.network.Product;
import org.example.progettofinale_client.network.ServerResponse;

import java.io.IOException;
import java.util.List;
import java.util.function.Consumer;

/**
 * ViewModel for the Products view. It handles the logic for loading products and buying a product.
 * It communicates with the {@link Network} class to communicate with the server.
**/
public class ProductsViewModel {

    /**
     * Loads the list of products from the server.
     * @return a {@link ServerResponse} containing a list of {@link Product} objects.
     * @throws IOException if there is an error communicating with the server.
    **/
    public ServerResponse<List<Product>> loadProducts() throws IOException {
        return Network.getInstance().getProducts();
    }

    /**
     * Buys a product by sending a request to the server.
     * @param product the {@link Product} to buy.
     * @param showMessage Function {@link ProductCardController#showMessage(String) } that accepts a message to show to the user.
    **/
    public void onBuy(Product product, Consumer<String> showMessage) {
        Task<ServerResponse<String>> task = new Task<ServerResponse<String>>() {
            @Override
            protected ServerResponse<String> call() throws Exception {
                return Network.getInstance().buyProduct(product);
            }
        };
        task.setOnSucceeded(e -> {
            ServerResponse<String> response = task.getValue();
            if(response.error() == null) {
                showMessage.accept("Product bought successfully!");
            } else {
                showMessage.accept("Error buying product: " + response.error());
            }
        });
        task.setOnFailed(e -> {
            showMessage.accept("Could not reach server: " + task.getException().getMessage());
        });
        new Thread(task).start();
    }
}