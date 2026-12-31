package org.example.progettofinale_client.ui.addProduct;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/**
 * Controller class for the Add Product view.
 * It uses the AddProductViewModel to handle the logic of adding a product.
**/
public class AddProductController {
    @FXML
    private TextField nameField;
    @FXML
    private TextField priceField;
    @FXML
    private TextField stockField;
    @FXML
    private Label errorLabel;
    @FXML
    private Button addButton;

    /**
     * The ViewModel for the Add Product view.
    **/
    private final AddProductViewModel addProductVM;

    /**
     * Constructor for the AddProductController.
     * @param addProductVM The ViewModel for the Add Product view.
    **/
    public AddProductController(AddProductViewModel addProductVM) {
        this.addProductVM = addProductVM;
    }

    /**
     * It binds the Ui elements to the ViewModel properties
    **/
    @FXML
    public void initialize(){
        nameField.textProperty().bindBidirectional(addProductVM.productNameProperty());
        priceField.textProperty().bindBidirectional(addProductVM.productPriceProperty());
        stockField.textProperty().bindBidirectional(addProductVM.stockProperty());
        errorLabel.textProperty().bind(addProductVM.errorMessageProperty());
        addButton.disableProperty().bind(addProductVM.addProductButtonDisabledProperty());
        addProductVM.errorMessageProperty().addListener((observable, oldValue, newValue) -> {
            if(newValue != null && !newValue.equals("")){
                errorLabel.setVisible(true);
                errorLabel.setManaged(true);
            }
            else {
                errorLabel.setVisible(false);
                errorLabel.setManaged(false);
            }
        });
    }

    /**
     * Function called when the user clicks the Add Product button.
    **/
    @FXML
    public void onAddProduct(){
        addProductVM.addProduct();
    }
}
