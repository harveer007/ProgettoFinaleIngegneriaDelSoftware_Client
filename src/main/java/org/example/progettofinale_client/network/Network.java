package org.example.progettofinale_client.network;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.*;
import java.net.Socket;
import java.util.List;

/**
 * Network class is a singleton that manages the connection to the server and handles requests and responses
 *
**/
public class Network {
    private static final String HOST = "localhost";
    private static final int PORT_NO = 1234;
    private static volatile Network INSTANCE = null;
    private static final ObjectMapper mapper = new ObjectMapper();
    private final Socket socket;
    private final BufferedReader input;
    private final DataOutputStream output;

    /**
     * Returns the singleton instance of the Network class. If the instance does not exist, it creates a new one
     *
     * @return Network instance
     * @throws IOException if the connection or streams cannot be established
    **/
    public static Network getInstance() throws IOException {
        if (INSTANCE != null) return INSTANCE;
        synchronized (Network.class) {
            if (INSTANCE == null) {
                INSTANCE = new Network();
            }
            return INSTANCE;
        }

    }

    /**
     * Open a connection to the server and initializes the input and output streams
     * This constructor is private to enforce the singleton pattern
     *
     * @throws IOException If an I/O error occurs when creating the socket or streams
    **/
    private Network() throws IOException {
        this.socket = new Socket(HOST, PORT_NO);
        this.input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        this.output = new DataOutputStream(socket.getOutputStream());
    }

    /**
     * Sends a request to the server and waits for the response
     * Access is synchronized to ensure that only one request is handled at a time
     *
     * @param request The String to send to the server
     * @return The response from the server with JSON format of {@link ServerResponse}
     * @throws IOException If an I/O error occurs when sending the request or reading the response
    **/
    private synchronized String sendRequest(String request) throws IOException {
        output.writeBytes(request.trim() + "\n");
        output.flush();
        String response = input.readLine();
        if (response == null) throw new IOException("Server closed the connection");
        return response;
    }

    /**
     * Gets the list of available products( stock > 0 ) from the server
     *
     * @return Returns a {@link ServerResponse} containing a list of {@link Product} objects
     * @throws IOException If an I/O error occurs when sending the request or reading the response
    **/
    public synchronized ServerResponse<List<Product>> getProducts() throws IOException {
        String response = sendRequest("GET$products/");
        return mapper.readValue(response, new TypeReference<ServerResponse<List<Product>>>(){});
    }

    /**
     * Gets the list of user owned products from the server
     *
     * @return Returns a {@link ServerResponse} containing a list of {@link Product} objects
     * @throws IOException If an I/O error occurs when sending the request or reading the response
    **/
    public synchronized ServerResponse<List<Product>> getOrders() throws  IOException {
        String response = sendRequest("GET$orders/");
        return mapper.readValue(response, new TypeReference<ServerResponse<List<Product>>>(){});
    }

    /**
     * Tries to login the user with the provided credentials
     *
     * @param user the {@link User} object containing the username and password for login
     * @return Returns a {@link ServerResponse} containing the result of the login operation
     * @throws IOException If an I/O error occurs when sending the request or reading the response
    **/
    public synchronized ServerResponse<String> login(User user) throws IOException {
        String response = sendRequest("POST$login/|" + mapper.writeValueAsString(user));
        return mapper.readValue(response, new TypeReference<ServerResponse<String>>(){});
    }

    /**
     * Logs out the current user
     *
     * @return Returns a {@link ServerResponse} containing the result of the logout operation.
     * @throws IOException If an I/O error occurs when sending the request or reading the response.
    **/
    public synchronized ServerResponse<String> logout() throws IOException {
        String response = sendRequest("POST$logout/|");
        return mapper.readValue(response, new TypeReference<ServerResponse<String>>(){});
    }

    /**
     * Sends the request to buy a product
     *
     * @param product the {@link Product} object containing the product information for purchase
     * @return Returns a {@link ServerResponse} containing the result of the purchase operation
     * @throws IOException If an I/O error occurs when sending the request or reading the response
    **/
    public synchronized ServerResponse<String> buyProduct(Product product) throws IOException {
        String response = sendRequest("POST$buyProduct/|" + mapper.writeValueAsString(product));
        return mapper.readValue(response, new TypeReference<ServerResponse<String>>(){});
    }

    /**
     * Sends a request to the server to return a product.
     *
     * @param product the {@link Product} object containing the product information for return.
     * @return Returns a {@link ServerResponse} containing the result of the return operation.
     * @throws IOException If an I/O error occurs when sending the request or reading the response.
    **/
    public synchronized ServerResponse<String> returnProduct(Product product) throws IOException {
        String response = sendRequest("POST$returnProduct/|" + mapper.writeValueAsString(product));
        return mapper.readValue(response, new TypeReference<ServerResponse<String>>(){});
    }

    /**
     * Sends a request to the server to add a new product.
     *
     * @param product the {@link Product} object containing the product information for the new product.
     * @return Returns a {@link ServerResponse} containing the result of the addition operation.
     * @throws IOException If an I/O error occurs when sending the request or reading the response.
    **/
    public synchronized ServerResponse<String> addProduct(Product product) throws IOException {
        String response = sendRequest("POST$addProduct/|" + mapper.writeValueAsString(product));
        return mapper.readValue(response, new TypeReference<ServerResponse<String>>(){});
    }
}