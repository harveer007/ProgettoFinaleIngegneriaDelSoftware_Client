package org.example.progettofinale_client.network;

/**
 * ServerResponse record class used for sending responses from the server to the client
 * <p>
 * @param error contains error message if any, otherwise null
 * @param data contains the response data if any, otherwise null
 * @param <T> the type of the response data
 **/
public record ServerResponse<T>(String error,T data){}