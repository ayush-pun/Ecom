package com.ayush.SpringEcom.model.dto;

public record OrderItemRequest(
        int productId,
        int quantity
) {}
