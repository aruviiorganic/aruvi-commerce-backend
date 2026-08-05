package com.aruvi.aruvibackend.service;

import com.aruvi.aruvibackend.dto.DashboardSummaryResponse;
import com.aruvi.aruvibackend.entity.Product;
import com.aruvi.aruvibackend.entity.Sale;
import com.aruvi.aruvibackend.enums.OrderStatus;
import com.aruvi.aruvibackend.repository.OrderRepository;
import com.aruvi.aruvibackend.repository.ProductRepository;
import com.aruvi.aruvibackend.repository.SaleRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class DashboardService {

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final SaleRepository saleRepository;

    public DashboardService(
            ProductRepository productRepository,
            OrderRepository orderRepository,
            SaleRepository saleRepository
    ) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
        this.saleRepository = saleRepository;
    }

    public DashboardSummaryResponse getSummary() {

        LocalDate today = LocalDate.now();

        LocalDateTime start = today.atStartOfDay();

        LocalDateTime end = today.plusDays(1).atStartOfDay();

        List<Sale> todaySales =
                saleRepository.findBySaleDateBetween(
                        start,
                        end
                );

        BigDecimal revenue =
                todaySales.stream()

                        .map(Sale::getTotalAmount)

                        .reduce(
                                BigDecimal.ZERO,
                                BigDecimal::add
                        );

        BigDecimal inventoryValue =
                productRepository.findAll()

                        .stream()

                        .map(product ->

                                BigDecimal.valueOf(
                                                product.getSellingPrice()
                                        )

                                        .multiply(

                                                BigDecimal.valueOf(
                                                        product.getStock()
                                                )

                                        )

                        )

                        .reduce(
                                BigDecimal.ZERO,
                                BigDecimal::add
                        );

        return DashboardSummaryResponse.builder()

                .totalProducts(
                        productRepository.count()
                )

                .activeProducts(
                        productRepository.countByIsActiveTrue()
                )

                .lowStockProducts(
                        productRepository.countByStockLessThanEqual(20)
                )

                .outOfStockProducts(
                        productRepository.countByStock(0)
                )

                .totalOrders(
                        orderRepository.count()
                )

                .pendingOrders(
                        orderRepository.countByStatus(
                                OrderStatus.PENDING_PAYMENT
                        )
                )

                .todaySales(
                        (long) todaySales.size()
                )

                .todayRevenue(
                        revenue
                )

                .inventoryValue(
                        inventoryValue
                )

                .build();

    }

}