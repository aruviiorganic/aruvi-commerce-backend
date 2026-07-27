package com.aruvi.aruvibackend.service;

import com.aruvi.aruvibackend.dto.CreateRazorpayOrderResponse;
import com.aruvi.aruvibackend.entity.Payment;
import com.aruvi.aruvibackend.exception.PaymentNotFoundException;
import com.aruvi.aruvibackend.repository.PaymentRepository;
import com.razorpay.RazorpayClient;
import lombok.RequiredArgsConstructor;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.aruvi.aruvibackend.dto.VerifyPaymentRequest;
import com.aruvi.aruvibackend.entity.Order;
import com.aruvi.aruvibackend.enums.OrderStatus;
import com.aruvi.aruvibackend.enums.PaymentStatus;
import com.razorpay.Utils;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class RazorpayService {

    @Value("${razorpay.key-secret}")
    private String keySecret;

    private final RazorpayClient razorpayClient;
    private final PaymentRepository paymentRepository;

    @Value("${razorpay.key-id}")
    private String keyId;

    public CreateRazorpayOrderResponse createOrder(Long paymentId)
            throws Exception {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new PaymentNotFoundException(paymentId));

        JSONObject request = new JSONObject();

        request.put("amount",
                (int) (payment.getAmount() * 100));

        request.put("currency", "INR");

        request.put("receipt",
                "PAYMENT_" + payment.getId());

        com.razorpay.Order razorpayOrder =
                razorpayClient.orders.create(request);

        payment.setRazorpayOrderId(
                razorpayOrder.get("id"));

        paymentRepository.save(payment);

        Long amountInPaise = Math.round(payment.getAmount() * 100);

        return new CreateRazorpayOrderResponse(
                payment.getId(),
                razorpayOrder.get("id"),
                keyId,
                amountInPaise,
                "INR"
        );
    }

    @Transactional
    public void verifyPayment(VerifyPaymentRequest request) throws Exception {

        Payment payment = paymentRepository
                .findByRazorpayOrderId(request.getRazorpayOrderId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Payment not found"));

        JSONObject attributes = new JSONObject();

        attributes.put("razorpay_order_id",
                request.getRazorpayOrderId());

        attributes.put("razorpay_payment_id",
                request.getRazorpayPaymentId());

        attributes.put("razorpay_signature",
                request.getRazorpaySignature());

        boolean verified =
                Utils.verifyPaymentSignature(attributes, keySecret);

        if (!verified) {

            payment.setPaymentStatus(PaymentStatus.FAILED);
            paymentRepository.save(payment);

            throw new IllegalArgumentException("Invalid payment signature");
        }

        payment.setPaymentStatus(PaymentStatus.SUCCESS);
        payment.setRazorpayPaymentId(request.getRazorpayPaymentId());
        payment.setRazorpaySignature(request.getRazorpaySignature());
        payment.setTransactionId(request.getRazorpayPaymentId());
        payment.setPaymentDate(LocalDateTime.now());

        Order order = payment.getOrder();
        order.setStatus(OrderStatus.PLACED);

        paymentRepository.save(payment);
    }

}