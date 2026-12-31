package org.example.progettofinale_client.ui.products;

import javafx.concurrent.Task;
import org.example.progettofinale_client.network.Network;
import org.example.progettofinale_client.network.Product;
import org.example.progettofinale_client.network.ServerResponse;

import java.io.IOException;
import java.util.List;
import java.util.function.Consumer;

public class ProductsViewModel {

    public ServerResponse<List<Product>> loadProducts() throws IOException {
        return Network.getInstance().getProducts();
    }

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