package com.javatechie.spring_transaction.controller;

import com.javatechie.spring_transaction.entity.Order;
import com.javatechie.spring_transaction.service.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderProcessingController {
    private final OrderProcessingService orderProcessingService;
    private final ReadUncommittedDemo readUncommittedDemo;
    private final ReadCommittedDemo readCommittedDemo;
    private final RepeatableReadDemo repeatableReadDemo;
    private final SerializableDemo serializableDemo;

    public OrderProcessingController(
            OrderProcessingService orderProcessingService,
            ReadUncommittedDemo readUncommittedDemo,
            ReadCommittedDemo readCommittedDemo,
            RepeatableReadDemo repeatableReadDemo,
            SerializableDemo serializableDemo
    ) {
        this.orderProcessingService = orderProcessingService;
        this.readUncommittedDemo = readUncommittedDemo;
        this.readCommittedDemo = readCommittedDemo;
        this.repeatableReadDemo = repeatableReadDemo;
        this.serializableDemo = serializableDemo;
    }

    /**
     * Endpoint to process an order.
     * @param order The order to be processed.
     * @return A message indicating the result of the order processing.
     */
    @PostMapping
    public ResponseEntity<?> placeOrder(@RequestBody Order order) {
        return ResponseEntity.ok(orderProcessingService.placeAnOrder(order));
    }

    @GetMapping("/isolation")
    public String testIsolation() throws InterruptedException {
//        readUncommittedDemo.testReadUncommitted(1);
//        readUncommittedDemo.testReadUncommitted(1);
//        repeatableReadDemo.demonstrateRepeatableRead(1);
        serializableDemo.testSerializableIsolation(1);
        return "success";
    }
}
