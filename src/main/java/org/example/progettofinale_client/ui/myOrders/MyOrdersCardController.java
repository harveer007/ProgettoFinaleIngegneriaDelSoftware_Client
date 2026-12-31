package org.example.progettofinale_client.ui.myOrders;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import org.example.progettofinale_client.network.Product;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class MyOrdersCardController {
    @FXML
    private Label productName;
    @FXML
    private Label productDescription;
    @FXML
    private Label productPrice;
    @FXML
    private Label errorLabel;
    @FXML
    private Button buyButton;
    private Product product;
    private final BiConsumer<Product, Consumer<String>> returnProduct;

    @FXML
    public void onBuy() {
        buyButton.setDisable(true);
        returnProduct.accept(product, this::showMessage);
    }

    @FXML
    public void initialize(){
        buyButton.setText("Return");
    }

    private void showMessage(String message) {
        errorLabel.setText(message);
        errorLabel.setVisible(true);
        errorLabel.setManaged(true);
        buyButton.setDisable(false);
    }


    public MyOrdersCardController(BiConsumer<Product,Consumer<String>> returnProduct) {
        this.returnProduct = returnProduct;
    }

    public void setProduct(Product product) {
        this.product = product;
        productName.setText(product.name());
        productDescription.setText("Owned: " + product.stock());
        productPrice.setText(String.format("€%.2f", product.princeInCents()/100.0));
    }
}
