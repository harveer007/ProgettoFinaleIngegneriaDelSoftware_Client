package org.example.progettofinale_client.ui.products;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.example.progettofinale_client.network.Product;

public class ProductCardController {
    @FXML
    private Label productName;
    @FXML
    private Label productDescription;
    @FXML
    private Label productPrice;
    @FXML
    private Label errorLabel;

    public void setProduct(Product product) {
        productName.setText(product.name());
        productDescription.setText("Stock: " + product.stock());
        productPrice.setText(String.format("$%.2f", product.princeInCents()/100.0));
    }

    @FXML
    public void onBuy() {

    }
}
