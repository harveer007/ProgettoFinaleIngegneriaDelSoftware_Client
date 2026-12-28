package org.example.progettofinale_client.network;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.*;
import java.net.Socket;
import java.util.List;


public class Network {
    private static final String HOST = "localhost";
    private static final int PORT_NO = 1234;
    private static volatile Network INSTANCE = null;
    private static final ObjectMapper mapper = new ObjectMapper();
    private Socket socket;
    private BufferedReader input;
    private DataOutputStream output;

    public static Network getInstance() throws IOException {
        if (INSTANCE != null) return INSTANCE;
        synchronized (Network.class) {
            if (INSTANCE == null) {
                INSTANCE = new Network();
            }
            return INSTANCE;
        }

    }

    Network() throws IOException {
        this.socket = new Socket(HOST, PORT_NO);
        this.input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        this.output = new DataOutputStream(socket.getOutputStream());
    }

    private synchronized String sendRequest(String request) throws IOException {
        output.writeBytes(request.trim() + "\n");
        output.flush();
        String response = input.readLine();
        if (response == null) throw new IOException("Server closed the connection");
        return response;
    }

    public synchronized ServerResponse<List<Product>> getProducts() throws IOException {
        String response = sendRequest("GET$products/");
        return mapper.readValue(response, new TypeReference<ServerResponse<List<Product>>>(){});
    }

    public synchronized ServerResponse<List<Product>> getOrders() throws  IOException {
        String response = sendRequest("GET$orders/");
        return mapper.readValue(response, new TypeReference<ServerResponse<List<Product>>>(){});
    }

    public synchronized ServerResponse<String> login(User user) throws IOException {
        String response = sendRequest("POST$login/|" + mapper.writeValueAsString(user));
        return mapper.readValue(response, new TypeReference<ServerResponse<String>>(){});
    }

    public synchronized ServerResponse<String> logout() throws IOException {
        String response = sendRequest("POST$logout/|");
        return mapper.readValue(response, new TypeReference<ServerResponse<String>>(){});
    }

    public synchronized ServerResponse<String> buyProduct(Product product) throws IOException {
        String response = sendRequest("POST$buyProduct/|" + mapper.writeValueAsString(product));
        return mapper.readValue(response, new TypeReference<ServerResponse<String>>(){});
    }

    public synchronized ServerResponse<String> returnProduct(Product product) throws IOException {
        String response = sendRequest("POST$returnProduct/|" + mapper.writeValueAsString(product));
        return mapper.readValue(response, new TypeReference<ServerResponse<String>>(){});
    }

    public synchronized ServerResponse<List<Product>> addProduct(Product product) throws IOException {
        String response = sendRequest("POST$addProduct/|" + mapper.writeValueAsString(product));
        return mapper.readValue(response, new TypeReference<ServerResponse<List<Product>>>(){});
    }

}