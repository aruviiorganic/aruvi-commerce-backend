package com.aruvi.aruvibackend.controller;

import com.aruvi.aruvibackend.dto.CreateRazorpayOrderResponse;
import com.aruvi.aruvibackend.dto.VerifyPaymentRequest;
import com.aruvi.aruvibackend.service.RazorpayService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final RazorpayService razorpayService;

    @PostMapping("/{paymentId}/create-order")
    public CreateRazorpayOrderResponse createRazorpayOrder(
            @PathVariable Long paymentId) throws Exception {

        return razorpayService.createOrder(paymentId);
    }

    @PostMapping("/verify")
    public ResponseEntity<String> verifyPayment(
            @Valid @RequestBody VerifyPaymentRequest request)
            throws Exception {

        razorpayService.verifyPayment(request);

        return ResponseEntity.ok("Payment verified successfully");
    }
}