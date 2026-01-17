package com.bookstore.service;

import com.bookstore.dto.PaymentDto;
import com.bookstore.entity.Order;
import com.bookstore.entity.Payment;
import com.bookstore.repository.OrderRepository;
import com.bookstore.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class PaymentService {
    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private OrderRepository orderRepository;

    public Payment processPayment(PaymentDto paymentDto, Long userId) {
        Order order = orderRepository.findById(paymentDto.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (!order.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized");
        }

        if (order.getPayment() != null) {
            throw new RuntimeException("Payment already processed");
        }

        // Update order with shipping information from payment form
        if (paymentDto.getShippingAddress() != null && !paymentDto.getShippingAddress().trim().isEmpty()) {
            order.setShippingAddress(paymentDto.getShippingAddress());
        }
        if (paymentDto.getShippingPhone() != null && !paymentDto.getShippingPhone().trim().isEmpty()) {
            order.setShippingPhone(paymentDto.getShippingPhone());
        }

        Payment payment = new Payment();
        payment.setOrder(order);
        payment.setAmount(order.getTotalAmount());
        payment.setPaymentMethod(paymentDto.getPaymentMethod());
        payment.setStatus(Payment.PaymentStatus.PENDING);

        // Simulate payment processing
        // In a real application, you would integrate with a payment gateway here
        if (paymentDto.getPaymentMethod() == Payment.PaymentMethod.CASH_ON_DELIVERY) {
            payment.setStatus(Payment.PaymentStatus.PENDING);
            // For cash on delivery, order stays as PENDING until payment is received
        } else {
            // Simulate successful payment
            payment.setStatus(Payment.PaymentStatus.COMPLETED);
            payment.setTransactionId(UUID.randomUUID().toString());
            
            if (paymentDto.getCardNumber() != null && paymentDto.getCardNumber().length() >= 4) {
                String last4 = paymentDto.getCardNumber().substring(
                    Math.max(0, paymentDto.getCardNumber().length() - 4)
                );
                payment.setCardNumber("****" + last4);
            }

            // Update order status to PROCESSING for paid orders
            order.setStatus(Order.OrderStatus.PROCESSING);
        }
        
        // Save order with updated shipping info and status
        orderRepository.save(order);

        // Set bidirectional relationship
        order.setPayment(payment);
        
        // Save payment (owning side of the relationship)
        Payment savedPayment = paymentRepository.save(payment);
        
        return savedPayment;
    }

    public Payment getPaymentByOrderId(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        return order.getPayment();
    }
}

