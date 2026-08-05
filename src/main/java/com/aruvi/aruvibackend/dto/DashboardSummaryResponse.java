package com.aruvi.aruvibackend.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class DashboardSummaryResponse {

    private Long totalProducts;

    private Long activeProducts;

    private Long lowStockProducts;

    private Long outOfStockProducts;

    private Long totalOrders;

    private Long pendingOrders;

    private Long todaySales;

    private BigDecimal todayRevenue;

    private BigDecimal inventoryValue;

}