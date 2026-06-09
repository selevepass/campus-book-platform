package com.campus.book.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class BookCreateRequest {
    @NotBlank(message = "书名不能为空")
    private String title;

    private String isbn;
    private String author;
    private String publisher;

    @NotNull(message = "分类不能为空")
    private Long categoryId;

    private BigDecimal originalPrice;

    @NotNull(message = "售价不能为空")
    @Positive(message = "售价必须大于0")
    private BigDecimal salePrice;

    @NotNull(message = "新旧程度不能为空")
    private Integer conditionLevel;

    private String description;

    @NotNull(message = "库存不能为空")
    @Positive(message = "库存必须大于0")
    private Integer stock;

    private List<String> images;
}