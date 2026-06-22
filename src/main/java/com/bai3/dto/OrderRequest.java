package com.bai3.dto;

import lombok.Data;
import java.util.List;

@Data
public class OrderRequest {
    private List<CartItemDto> items;

    @Data
    public static class CartItemDto {
        private Long productId;
        private Integer quantity;
    }
}
