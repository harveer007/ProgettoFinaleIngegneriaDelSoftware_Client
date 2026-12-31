package org.example.progettofinale_client.ui.myOrders;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import org.example.progettofinale_client.network.Product;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

/**
 * This controller manages the display and interaction of a single purchased product card.
**/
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
    /**
     * Callback used to handle the returning of a product and display messages to the user.
    **/
    private final BiConsumer<Product, Consumer<String>> returnProduct;

    /**
     * Function called when the return button is clicked.
    **/
    @FXML
    public void onBuy() {
        buyButton.setDisable(true);
        returnProduct.accept(product, this::showMessage);
    }

    /**
     * Displays a new text for button because we are reusing the same fxml card file for both products and myOrders.
    **/
    @FXML
    public void initialize(){
        buyButton.setText("Return");
    }

    /**
     * Displays a message to the user, used for showing errors or confirmations.
     * @param message the message to be displayed
    **/
    private void showMessage(String message) {
        errorLabel.setText(message);
        errorLabel.setVisible(true);
        errorLabel.setManaged(true);
        buyButton.setDisable(false);
    }



    /**
     * Constructor for the MyOrdersCardController.
     * @param returnProduct a two parameter function that handles the returning of a product and displays messages to the user
    **/
    public MyOrdersCardController(BiConsumer<Product,Consumer<String>> returnProduct) {
        this.returnProduct = returnProduct;
    }

    /**
     * Sets the product to be displayed in the card and updates the UI components.
     * @param product the product to be displayed
    **/
    public void setProduct(Product product) {
        this.product = product;
        productName.setText(product.name());
        productDescription.setText("Owned: " + product.stock());
        productPrice.setText(String.format("€%.2f", product.princeInCents()/100.0));
    }
}
