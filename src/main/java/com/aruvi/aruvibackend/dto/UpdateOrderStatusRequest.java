package com.aruvi.aruvibackend.dto;

import com.aruvi.aruvibackend.enums.OrderStatus;
import lombok.Data;

@Data
public class UpdateOrderStatusRequest {

    private OrderStatus status;
}