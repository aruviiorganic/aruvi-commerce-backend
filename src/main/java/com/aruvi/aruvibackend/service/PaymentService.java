package com.aruvi.aruvibackend.service;

import com.aruvi.aruvibackend.entity.Order;
import com.aruvi.aruvibackend.entity.Payment;
import com.aruvi.aruvibackend.enums.PaymentMethod;
import com.aruvi.aruvibackend.enums.PaymentStatus;
import com.aruvi.aruvibackend.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public Payment createPayment(Order order,
                                 PaymentMethod paymentMethod,
                                 Double amount) {

        Payment payment = new Payment();

        payment.setOrder(order);
        payment.setAmount(amount);
        payment.setPaymentMethod(paymentMethod);
        payment.setPaymentDate(LocalDateTime.now());

        if (paymentMethod == PaymentMethod.COD) {

            payment.setPaymentStatus(PaymentStatus.PENDING);

            // COD has no online transaction yet
            payment.setTransactionId(null);

        } else {

            // Razorpay implementation will come later
            payment.setPaymentStatus(PaymentStatus.PENDING);

            // Will store Razorpay Payment ID later
            payment.setTransactionId(null);
        }

        return paymentRepository.save(payment);
    }
}