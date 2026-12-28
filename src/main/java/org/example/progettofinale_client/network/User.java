package org.example.progettofinale_client.network;

/**
 * Represents a user in the system with a username and password.
 * @param username the username of the user
 * @param password the password of the user
**/
public record User(
        String username,
        String password
) {}