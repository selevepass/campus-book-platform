package com.campus.book.dto;

import lombok.Data;

@Data
public class BookQueryRequest {
    private String keyword;
    private Long categoryId;
    private Integer conditionLevel;
    private BigDecimal minPrice;
    private BigDecimal maxPrice;
    private Integer sellerType;
    private Integer status;
    private String sortBy = "createdAt";
    private String sortOrder = "desc";
    private Integer page = 1;
    private Integer size = 10;
}