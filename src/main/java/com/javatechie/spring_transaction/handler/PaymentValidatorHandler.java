package com.javatechie.spring_transaction.handler;

import com.javatechie.spring_transaction.entity.AuditLog;
import com.javatechie.spring_transaction.entity.Order;
import com.javatechie.spring_transaction.repository.AuditLogRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Component
public class PaymentValidatorHandler {

    private final AuditLogRepository auditLogRepository;

    public PaymentValidatorHandler(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

//    @Transactional(propagation = Propagation.MANDATORY)
    @Transactional(propagation = Propagation.NESTED)
    public void validatePayment(Order order) {
        // Assume payment processing happens here
        boolean paymentSuccessful = false;

        // If payment is unsuccessful, we log the payment fail
        if(!paymentSuccessful) {
            AuditLog paymentFailureLog = new AuditLog();
            paymentFailureLog.setOrderId(Long.valueOf(order.getId()));
            paymentFailureLog.setAction("Payment Failed for Order");
            paymentFailureLog.setTimestamp(LocalDateTime.now());

            if(order.getTotalPrice()> 1000) {
                throw new RuntimeException("Error in payment validator");
            }

            // Save the payment failure log
            auditLogRepository.save(paymentFailureLog);
        }
    }
}
