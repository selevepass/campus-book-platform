package com.campus.book.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class BookUpdateRequest {
    private String title;
    private String isbn;
    private String author;
    private String publisher;
    private Long categoryId;
    private BigDecimal originalPrice;
    private BigDecimal salePrice;
    private Integer conditionLevel;
    private String description;
    private Integer stock;
    private List<String> images;
    private Integer status;
}