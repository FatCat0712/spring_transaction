package com.javatechie.spring_transaction.service;

import com.javatechie.spring_transaction.entity.Order;
import com.javatechie.spring_transaction.entity.Product;
import com.javatechie.spring_transaction.handler.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderProcessingService {
    private final OrderHandler orderHandler;
    private final InventoryHandler inventoryHandler;
    private final AuditLogHandler auditLogHandler;
    private final PaymentValidatorHandler paymentValidatorHandler;
    private final NotificationHandler notificationHandler;
    private final ProductRecommendationHandler productRecommendationHandler;


    public OrderProcessingService(
            OrderHandler orderHandler,
            InventoryHandler inventoryHandler,
            AuditLogHandler auditLogHandler,
            PaymentValidatorHandler paymentValidatorHandler,
            NotificationHandler notificationHandler,
            ProductRecommendationHandler productRecommendationHandler
    ) {
        this.orderHandler = orderHandler;
        this.inventoryHandler = inventoryHandler;
        this.auditLogHandler = auditLogHandler;
        this.paymentValidatorHandler = paymentValidatorHandler;
        this.notificationHandler = notificationHandler;
        this.productRecommendationHandler = productRecommendationHandler;

    }

    /*
    * REQUIRED: join an existing transaction or create a new one if not exist
    * REQUIRES_NEW: Always create a new transaction, suspending if any existing transaction exists
    * MANDATORY: Require an existing transaction, if nothing found it will throw exception
    * NEVER: Ensure the method will run without transaction, throw an exception if found any
    * NOT_SUPPORTED: Execute method without transaction, suspending any active transaction
    * SUPPORTS: Supports if there is any active transaction, if not execute without transaction
    * NESTED: Execute within a nested transaction ,allowing nested transaction to rollback independently
    * if there is any exception without impacting outer transaction
    *
    *
    * */
    // isolation: controls the visibility of changes made by one transaction to other transaction
    // Outer transaction
    @Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.DEFAULT)
    public Order placeAnOrder(Order order) {
       // get product inventory
        Product product = inventoryHandler.getProduct(order.getProductId());

        // validate stock availability
        validateStockAvailability(order, product);

        // update total price in order entity
        order.setTotalPrice(product.getPrice() * order.getQuantity());

        Order saveOrder = null;
        try {
            // save order
            saveOrder = orderHandler.saveOrder(order);

            // update stock in inventory
            updateInventoryStock(order, product);
            auditLogHandler.logAuditDetails(order, "order placement succeeded");
        } catch (Exception e) {
            // REQUIRES_NEW propagation
            auditLogHandler.logAuditDetails(order, "order placement failed");
        }

        // retries 3
        // sendOrderConfirmation();
        //notificationHandler.sendOrderConfirmationNotification(order);

        // validatePayment()
        paymentValidatorHandler.validatePayment(order);
        //productRecommendatonHandler.getRecommendations();
//        getCustomerDetails();
        return saveOrder;
    }

    @Transactional(propagation = Propagation.SUPPORTS)
    public void getCustomerDetails() {
        System.out.println("Customer details fetched !!!");
    }

    public void processOrder(Order order) {
        // Step 1: Place the order
        Order savedOrder = placeAnOrder(order);

        // notify after placeAnOrder is successfully completed
        // Step 2: Send notification (non-transactional)
        notificationHandler.sendOrderConfirmationNotification(order);
    }

    private static void validateStockAvailability(Order order, Product product) {
        if (order.getQuantity() > product.getStockQuantity()) {
            throw new RuntimeException("Insufficient stock for product: " + order.getProductId());
        }
    }

    private void updateInventoryStock(Order order, Product product) {
        int availableStock = product.getStockQuantity() - order.getQuantity();
        product.setStockQuantity(availableStock);
        inventoryHandler.updateProductDetails(product);
    }
}
