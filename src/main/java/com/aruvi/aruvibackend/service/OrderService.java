package com.aruvi.aruvibackend.service;

import com.aruvi.aruvibackend.dto.OrderItemResponse;
import com.aruvi.aruvibackend.dto.OrderResponse;
import com.aruvi.aruvibackend.entity.*;
import com.aruvi.aruvibackend.enums.OrderStatus;
import com.aruvi.aruvibackend.inventory.InventoryTransactionType;
import com.aruvi.aruvibackend.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.aruvi.aruvibackend.entity.Payment;
import com.aruvi.aruvibackend.enums.PaymentMethod;
import com.aruvi.aruvibackend.enums.PaymentStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import com.aruvi.aruvibackend.mapper.OrderMapper;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderService {

    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final OrderRepository orderRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final InventoryService inventoryService;
    private final PaymentRepository paymentRepository;

    public OrderResponse placeOrder(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        if (cart.getCartItems().isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.PENDING_PAYMENT);
        order.setOrderDate(LocalDateTime.now());

        List<OrderItem> orderItems = new ArrayList<>();
        double totalAmount = 0.0;

        for (CartItem cartItem : cart.getCartItems()) {

            Product product = cartItem.getProduct();

            inventoryService.reduceStock(product, cartItem.getQuantity());

            OrderItem orderItem = new OrderItem();

            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(product.getSellingPrice());

            orderItems.add(orderItem);

            totalAmount += product.getSellingPrice() * cartItem.getQuantity();
        }
        order.setOrderItems(orderItems);

        order.setTotalAmount(totalAmount);

        Order savedOrder = orderRepository.save(order);

        Payment payment = new Payment();

        payment.setOrder(savedOrder);

        payment.setAmount(totalAmount);

        payment.setPaymentMethod(PaymentMethod.RAZORPAY);

        payment.setPaymentStatus(PaymentStatus.PENDING);

        savedOrder.setPayment(payment);

        paymentRepository.save(payment);

        cartItemRepository.deleteAll(cart.getCartItems());

        cart.getCartItems().clear();

        cartRepository.save(cart);

        return OrderMapper.toResponse(savedOrder);
    }
    public List<OrderResponse> getMyOrders(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Order> orders = orderRepository.findByUser(user);

        return orders.stream()
                .map(OrderMapper::toResponse)
                .toList();
    }

    public OrderResponse getOrderById(Long orderId, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Order order = orderRepository.findByIdAndUser(orderId, user)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        return OrderMapper.toResponse(order);
    }

    public OrderResponse cancelOrder(Long orderId, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Order order = orderRepository.findByIdAndUser(orderId, user)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (order.getStatus() != OrderStatus.PLACED &&
                order.getStatus() != OrderStatus.CONFIRMED) {
            throw new RuntimeException("Only PLACED or CONFIRMED orders can be cancelled");
        }

        for (OrderItem item : order.getOrderItems()) {

            Product product = item.getProduct();

            inventoryService.adjustStock(
                    product.getId(),
                    -item.getQuantity(),
                    InventoryTransactionType.SALE,
                    "Online Order"
            );
        }


        order.setStatus(OrderStatus.CANCELLED);

        Order savedOrder = orderRepository.save(order);

        return OrderMapper.toResponse(savedOrder);
    }
    public List<OrderResponse> getAllOrders() {

        List<Order> orders = orderRepository.findAll();

        return orders.stream()
                .map(OrderMapper::toResponse)
                .toList();
    }

    public OrderResponse updateOrderStatus(Long orderId, OrderStatus status) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (!isValidStatusTransition(order.getStatus(), status)) {
            throw new RuntimeException(
                    "Invalid status transition from "
                            + order.getStatus()
                            + " to "
                            + status);
        }

        order.setStatus(status);
        Order savedOrder = orderRepository.save(order);

        return OrderMapper.toResponse(savedOrder);
    }

    private boolean isValidStatusTransition(OrderStatus currentStatus,
                                            OrderStatus newStatus) {

        return switch (currentStatus) {
            case PENDING_PAYMENT -> false;
            case PLACED ->
                    newStatus == OrderStatus.CONFIRMED ||
                            newStatus == OrderStatus.CANCELLED;

            case CONFIRMED ->
                    newStatus == OrderStatus.SHIPPED ||
                            newStatus == OrderStatus.CANCELLED;

            case SHIPPED ->
                    newStatus == OrderStatus.OUT_FOR_DELIVERY;

            case OUT_FOR_DELIVERY ->
                    newStatus == OrderStatus.DELIVERED;

            case DELIVERED, CANCELLED ->
                    false;
        };
    }
}