package org.example.progettofinale_client.ui.myOrders;

import javafx.concurrent.Task;
import org.example.progettofinale_client.network.Network;
import org.example.progettofinale_client.network.Product;
import org.example.progettofinale_client.network.ServerResponse;

import java.io.IOException;
import java.util.List;
import java.util.function.Consumer;

/**
 * ViewModel class for the MyOrders view.
 * It fetches the list of purchased products from the server and provides a method to return a product.
**/
public class MyOrdersViewModel {
    /**
     * Loads the list of purchased products from the server.
     * @return A {@link ServerResponse} containing a list of purchased products or an error message.
     * @throws IOException If there is an issue with the network request.
    **/
    public ServerResponse<List<Product>> loadOrders() throws IOException {
        return Network.getInstance().getOrders();
    }

    /**
     * Returns a product to the server.
     * @param product The product to be returned.
     * @param showMessage callback function to display messages to the user provided by {@link MyOrdersCardController#showMessage(String)}.
    **/
    public void onReturn(Product product, Consumer<String> showMessage){
        Task<ServerResponse<String>> task = new Task<ServerResponse<String>>() {
            @Override
            protected ServerResponse<String> call() throws Exception {
                return Network.getInstance().returnProduct(product);
            }
        };
        task.setOnSucceeded(e -> {
            ServerResponse<String> response = task.getValue();
            if(response.error() == null) {
                showMessage.accept("Product Returned successfully!");
            } else {
                showMessage.accept("Error Returning product: " + response.error());
            }
        });
        task.setOnFailed(e -> {
            showMessage.accept("Could not reach server: " + task.getException().getMessage());
        });
        new Thread(task).start();
    }
}
