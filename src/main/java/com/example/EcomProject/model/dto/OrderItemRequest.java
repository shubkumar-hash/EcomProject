package com.example.EcomProject.model.dto;

public record OrderItemRequest(
        int productId,
        int quantity
) {}