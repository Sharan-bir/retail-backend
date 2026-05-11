package com.Synergy.synergy.dto.ProductDTO;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class UpdateProductRequest {

    private String name;

    private Long categoryId;

    private String description;

    private BigDecimal price;

    private Integer quantity;
}