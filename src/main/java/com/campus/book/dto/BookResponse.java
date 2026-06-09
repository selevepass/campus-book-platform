package com.campus.book.dto;

import com.campus.book.enums.BookStatus;
import com.campus.book.enums.ConditionLevel;
import com.campus.book.enums.SellerType;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class BookResponse {
    private Long id;
    private String isbn;
    private String title;
    private String author;
    private String publisher;
    private Long categoryId;
    private String categoryName;
    private BigDecimal originalPrice;
    private BigDecimal salePrice;
    private ConditionLevel conditionLevel;
    private String description;
    private Integer stock;
    private Long sellerId;
    private String sellerName;
    private SellerType sellerType;
    private BookStatus status;
    private Integer viewCount;
    private List<String> images;
    private LocalDateTime createdAt;
}