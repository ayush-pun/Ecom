package com.ayush.SpringEcom.model.dto;

import java.time.LocalDate;
import java.util.List;

public record orderResponse(
        String orderId,
        String customerId,
        String email,
        String status,
        LocalDate orderDate,
        List<OrderItemResponse> items
) {
}
