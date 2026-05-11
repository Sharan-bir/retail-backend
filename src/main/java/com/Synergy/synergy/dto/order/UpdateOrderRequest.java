package com.Synergy.synergy.dto.order;

import com.Synergy.synergy.entity.enums.OrderStatus;
import lombok.Data;

@Data
public class UpdateOrderRequest {

    private String deliveryAddress;

    private OrderStatus status;
}