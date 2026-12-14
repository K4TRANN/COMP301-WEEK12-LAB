package com.example.product.client;

import com.example.product.Product;
import com.example.product.ProductListRequest;
import com.example.product.ProductListResponse;
import com.example.product.ProductRequest;
import com.example.product.ProductServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

public class ProductClient {
    public static final String HOST = "localhost";
    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {
        ManagedChannel channel = ManagedChannelBuilder.forAddress(HOST, PORT)
                .usePlaintext()
                .build();

        try {
            ProductServiceGrpc.ProductServiceBlockingStub stub = ProductServiceGrpc.newBlockingStub(channel);

            // Task 4.1: Unary GetProduct (en az 3 mevcut ürün)
            System.out.println("=== Task 4.1: Unary GetProduct ===");
            for (int id : new int[]{101, 104, 105}) {
                Product product = stub.getProduct(ProductRequest.newBuilder().setProductId(id).build());
                printProduct(product);
            }

            // Task 4.1: Unary GetAvailableProducts
            System.out.println("\n=== Task 4.1: GetAvailableProducts ===");
            ProductListResponse availableResponse = stub.getAvailableProducts(ProductListRequest.newBuilder().build());
            for (Product product : availableResponse.getProductsList()) {
                printProduct(product);
            }

            // Task 4.2: NOT_FOUND hata yakalama
            System.out.println("\n=== Task 4.2: NOT_FOUND Error Handling ===");
            try {
                stub.getProduct(ProductRequest.newBuilder().setProductId(999).build());
            } catch (StatusRuntimeException e) {
                System.out.println("Expected error status: " + e.getStatus().getCode() + " - " + e.getStatus().getDescription());
            }

            // Task 4.3: 2 saniyelik deadline
            System.out.println("\n=== Task 4.3: 2-Second Deadline ===");
            try {
                Product productWithDeadline = stub.withDeadlineAfter(2, TimeUnit.SECONDS)
                        .getProduct(ProductRequest.newBuilder().setProductId(102).build());
                System.out.println("Completed within deadline: " + productWithDeadline.getName());
            } catch (StatusRuntimeException e) {
                if (e.getStatus().getCode() == Status.Code.DEADLINE_EXCEEDED) {
                    System.out.println("Caught DEADLINE_EXCEEDED: " + e.getStatus().getDescription());
                } else {
                    throw e;
                }
            }

            // Task 4.4: Server streaming
            System.out.println("\n=== Task 4.4: StreamProducts ===");
            Iterator<Product> productStream = stub.streamProducts(ProductListRequest.newBuilder().build());
            while (productStream.hasNext()) {
                Product streamedProduct = productStream.next();
                System.out.print("[Streamed] ");
                printProduct(streamedProduct);
            }

            // Task 5.1: Protobuf serileştirme ve geri çözme
            System.out.println("\n=== Task 5.1: Serialization & Deserialization ===");
            ProductRequest request = ProductRequest.newBuilder().setProductId(150).build();
            byte[] data = request.toByteArray();
            StringBuilder hex = new StringBuilder();
            for (byte value : data) {
                hex.append(String.format("%02X ", value & 0xFF));
            }
            System.out.println("Serialized hex: " + hex.toString().trim());
            ProductRequest parsed = ProductRequest.parseFrom(data);
            System.out.println("Parsed productId: " + parsed.getProductId());

        } finally {
            channel.shutdown().awaitTermination(5, TimeUnit.SECONDS);
        }
    }

    private static void printProduct(Product p) {
        System.out.printf("ID: %d | %s (%s) | $%.2f | Available: %b | Rating: %.1f%n",
                p.getProductId(), p.getName(), p.getCategory(), p.getPrice(), p.getAvailable(), p.getRating());
    }
}