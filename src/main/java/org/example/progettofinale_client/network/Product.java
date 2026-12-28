package org.example.progettofinale_client.network;

/**
 * Represents a product in the system with an ID, name, price in cents, and stock quantity.
 * @param id identifier of the product
 * @param name the name of the product
 * @param princeInCents the price of the product in cents
 * @param stock the available stock quantity of the product
**/
public record Product(
        int id,
        String name,
        int princeInCents,
        int stock
){}