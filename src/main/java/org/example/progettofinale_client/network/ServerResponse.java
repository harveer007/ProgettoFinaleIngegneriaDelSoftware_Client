package org.example.progettofinale_client.network;

public record ServerResponse<T>(String error,T data){}
