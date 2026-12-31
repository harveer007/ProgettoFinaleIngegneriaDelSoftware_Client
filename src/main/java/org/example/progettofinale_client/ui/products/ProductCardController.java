package org.example.progettofinale_client.ui.products;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import org.example.progettofinale_client.network.Product;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

/**
 * Controller for the product card UI component.
 * It manages the display of product information and handles user interactions such as buying a product.
**/
public class ProductCardController {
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
    /**
     * Callback used to handle the buying of a product and display messages to the user.
    **/
    private final BiConsumer<Product,Consumer<String>> buyProduct;

    /**
     * Function called when the buy button is clicked.
    **/
    @FXML
    public void onBuy() {
        buyButton.setDisable(true);
        buyProduct.accept(product, this::showMessage);
    }

    /**
     * Displays a message to the user, typically used for showing errors or confirmations.
     * @param message the message to be displayed
    **/
    private void showMessage(String message) {
        errorLabel.setText(message);
        errorLabel.setVisible(true);
        errorLabel.setManaged(true);
        buyButton.setDisable(false);
    }

    /**
     * Constructor for the ProductCardController.
     * @param buyProduct a two paramter function that handles the buying of a product and displays messages to the user
    **/
    public ProductCardController(BiConsumer<Product,Consumer<String>> buyProduct) {
        this.buyProduct = buyProduct;
    }

    /**
     * Sets the product to be displayed in the card and updates the UI components.
     * @param product the product to be displayed
    **/
    public void setProduct(Product product) {
        this.product = product;
        productName.setText(product.name());
        productDescription.setText("Stock: " + product.stock());
        productPrice.setText(String.format("€%.2f", product.princeInCents()/100.0));
    }

}
