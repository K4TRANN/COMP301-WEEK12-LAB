package com.example.product.client;

/**
 * TODO: Connect to localhost:9090 using a ManagedChannel and generated stub(s).
 * Implement the unary calls, NOT_FOUND handling, a two-second deadline,
 * server-streaming consumption and graceful channel shutdown.
 */
public class ProductClient {

    public static final String HOST = "localhost";
    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {
        // TODO: Create ManagedChannel.
        // TODO: Create generated blocking/asynchronous stub(s).
        // TODO: Test GetProduct and GetAvailableProducts.
        // TODO: Test NOT_FOUND and withDeadlineAfter(2, TimeUnit.SECONDS).
        // TODO: Consume StreamProducts and display products as they arrive.
        // TODO: Shut down the channel in a finally block.
        throw new UnsupportedOperationException("TODO: implement ProductClient");
    }
}
