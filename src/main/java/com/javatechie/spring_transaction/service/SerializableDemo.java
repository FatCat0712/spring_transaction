package com.javatechie.spring_transaction.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SerializableDemo {

    @Autowired
    private ProductService productService;

    public void testSerializableIsolation(int id) throws InterruptedException {
        // 50 -> 5
        // Start transaction A (Thread 1) to update the stock but not commit then roll back
        Thread threadA = new Thread(() -> {
            try {
                productService.updateStock(id, 5); // change stock to 5
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        // Start transaction B (Thread 2) to read the stock
        // 50
        Thread threadB = new Thread(() -> {
            try {
                Thread.sleep(1000);
               int stock = productService.checkStock(id);
                System.out.println("Transaction B: Final stock " + stock);
            } catch (Exception e) {
                System.out.println("Transaction B: Exception occurred: " + e.getMessage());
            }
        });

        // Start the threads
        threadA.start();
        threadB.start();

        // Wait for the threads to complete
        threadA.join();
        threadB.join();
    }



}
