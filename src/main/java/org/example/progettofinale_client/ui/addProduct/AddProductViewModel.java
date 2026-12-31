package org.example.progettofinale_client.ui.addProduct;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.concurrent.Task;
import org.example.progettofinale_client.network.Network;
import org.example.progettofinale_client.network.Product;
import org.example.progettofinale_client.network.ServerResponse;

public class AddProductViewModel {
    private final StringProperty productName = new SimpleStringProperty();
    private final StringProperty productPrice = new SimpleStringProperty();
    private final StringProperty stock = new SimpleStringProperty();
    private final StringProperty errorMessage = new SimpleStringProperty();
    private final BooleanProperty addProductButtonDisabled = new SimpleBooleanProperty(false);

    public StringProperty productNameProperty() {
        return productName;
    }

    public StringProperty stockProperty() {
        return stock;
    }

    public StringProperty productPriceProperty() {
        return productPrice;
    }

    public StringProperty errorMessageProperty() {
        return errorMessage;
    }

    public BooleanProperty addProductButtonDisabledProperty() { return addProductButtonDisabled; }

    public void addProduct() {
        String name = productName.get();
        int price;
        int stock;
        if (name == null || name.isBlank()) {
            errorMessage.set("Product name is required");
            return;
        }

        if (productPrice.get() == null || productPrice.get().isBlank()) {
            errorMessage.set("Product price is required");
            return;
        }
        if (this.stock.get() == null || this.stock.get().isBlank()) {
            errorMessage.set("Stock value is required");
            return;
        }
        try{
             price = (int)(Float.parseFloat(productPrice.get())*100);
        } catch (NumberFormatException e) {
            errorMessage.set("Product price must be a number");
            return;
        }
        try{
            stock = Integer.parseInt(this.stock.get());
        } catch (NumberFormatException e) {
            errorMessage.set("Stock value must be a number");
            return;
        }

        if (name == null || name.isEmpty()) {
            errorMessage.set("Product name Error");
            return;
        }
        if (price <= 0) {
            errorMessage.set("Product price must be greater than 0");
            return;
        }
        if (stock <= 0) {
            errorMessage.set("Stock value must be greater than 0");
            return;
        }
        addProductButtonDisabled.set(true);
        Task<ServerResponse<String>> task = createaddProductTask(name, price, stock);
        new Thread(task).start();
    }

    private Task<ServerResponse<String>> createaddProductTask(String name, int price, int stock) {
        Task<ServerResponse<String>> task = new Task<ServerResponse<String>>() {
            @Override
            protected ServerResponse<String> call() throws Exception {
                return Network.getInstance().addProduct(new Product(0, name, price, stock));
            }
        };
        task.setOnSucceeded(event -> {
            ServerResponse<String> response = task.getValue();
            if(response.error() == null){
                errorMessage.set("Product added successfully");
            } else {
                errorMessage.set("Failed to add product: " + response.error());
            }
            addProductButtonDisabled.set(false);
        });
        task.setOnFailed(event -> {
            errorMessage.set("Failed to add product: " + task.getException().getMessage());
            addProductButtonDisabled.set(false);
        });
        return task;
    }

}
