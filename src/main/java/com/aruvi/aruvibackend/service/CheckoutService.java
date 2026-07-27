package com.aruvi.aruvibackend.service;

import com.aruvi.aruvibackend.dto.CheckoutRequest;
import com.aruvi.aruvibackend.dto.CheckoutResponse;
import com.aruvi.aruvibackend.entity.*;
import com.aruvi.aruvibackend.enums.OrderStatus;
import com.aruvi.aruvibackend.exception.AddressNotFoundException;
import com.aruvi.aruvibackend.exception.CartNotFoundException;
import com.aruvi.aruvibackend.exception.UserNotFoundException;
import com.aruvi.aruvibackend.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CheckoutService {

    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final OrderRepository orderRepository;
    private final AddressRepository addressRepository;

    private final InventoryService inventoryService;
    private final PaymentService paymentService;

    public CheckoutResponse checkout(CheckoutRequest request,
                                     String email) {

        User user = getUser(email);

        Cart cart = getCart(user);

        Address address = getAddress(user, request.getAddressId());

        validateCart(cart);

        Order order = createOrder(user, address, cart);

        Payment payment = paymentService.createPayment(
                order,
                request.getPaymentMethod(),
                order.getTotalAmount()
        );

        clearCart(cart);

        return new CheckoutResponse(
                order.getId(),
                payment.getId(),
                order.getStatus(),
                payment.getPaymentStatus(),
                payment.getPaymentMethod(),
                order.getTotalAmount(),
                "Order placed successfully"
        );
    }

    private User getUser(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UserNotFoundException(email));
    }

    private Cart getCart(User user) {

        return cartRepository.findByUser(user)
                .orElseThrow(CartNotFoundException::new);
    }

    private Address getAddress(User user, Long addressId) {

        return addressRepository.findById(addressId)
                .filter(address -> address.getUser().getId().equals(user.getId()))
                .orElseThrow(() ->
                        new AddressNotFoundException(addressId));
    }

    private void validateCart(Cart cart) {

        if (cart.getCartItems().isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }
    }

    private Order createOrder(User user,
                              Address address,
                              Cart cart) {

        Order order = new Order();

        order.setUser(user);
        order.setDeliveryAddress(address);
        order.setStatus(OrderStatus.PLACED);
        order.setOrderDate(java.time.LocalDateTime.now());

        List<OrderItem> orderItems = new ArrayList<>();

        double totalAmount = 0.0;

        for (CartItem cartItem : cart.getCartItems()) {

            Product product = cartItem.getProduct();

            inventoryService.reduceStock(
                    product,
                    cartItem.getQuantity()
            );

            OrderItem orderItem = new OrderItem();

            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(product.getSellingPrice());

            orderItems.add(orderItem);

            totalAmount +=
                    product.getSellingPrice() *
                            cartItem.getQuantity();
        }

        order.setOrderItems(orderItems);

        order.setTotalAmount(totalAmount);

        return orderRepository.save(order);
    }

    private void clearCart(Cart cart) {

        cartItemRepository.deleteAll(cart.getCartItems());

        cart.getCartItems().clear();

        cartRepository.save(cart);
    }
}