package org.example.progettofinale_client.ui.products;

import org.example.progettofinale_client.network.Network;
import org.example.progettofinale_client.network.Product;
import org.example.progettofinale_client.network.ServerResponse;

import java.io.IOException;
import java.util.List;

public class ProductsViewModel {

    public ServerResponse<List<Product>> loadProducts() throws IOException {
        return Network.getInstance().getProducts();
    }
}
