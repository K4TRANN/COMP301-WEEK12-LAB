package com.example.product.server;

import com.example.product.repository.ProductRepository;
import io.grpc.Server;
import io.grpc.ServerBuilder;

import java.util.concurrent.TimeUnit;

/** TODO: Create and start the gRPC server on port 9090. */
public class ProductServer {

    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {
        // TODO: Create ProductRepository and ProductServiceImpl.
        ProductRepository repository = new ProductRepository();
        ProductServiceImpl productService = new ProductServiceImpl(repository);

        // TODO: Build the server, register the service and start it.
        Server server = ServerBuilder.forPort(PORT)
                .addService(productService)
                .build()
                .start();

        System.out.println("ProductServer started on port " + PORT);

        // TODO: Keep the server running and add a shutdown hook.
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("Shutting down gRPC sevenleri");
            try{
                server.shutdown().awaitTermination(5, TimeUnit.SECONDS);
            } catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        }));

        server.awaitTermination();
    }
}
