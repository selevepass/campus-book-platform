package com.campus.book.entity;

import com.campus.book.enums.BookStatus;
import com.campus.book.enums.ConditionLevel;
import com.campus.book.enums.SellerType;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "book")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 20)
    private String isbn;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(length = 100)
    private String author;

    @Column(length = 100)
    private String publisher;

    @Column(name = "category_id", nullable = false)
    private Long categoryId;

    @Column(name = "original_price", precision = 10, scale = 2)
    private BigDecimal originalPrice;

    @Column(name = "sale_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal salePrice;

    @Enumerated(EnumType.ORDINAL)
    @Column(name = "condition_level", nullable = false)
    private ConditionLevel conditionLevel = ConditionLevel.GOOD;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private Integer stock = 1;

    @Column(name = "seller_id", nullable = false)
    private Long sellerId;

    @Enumerated(EnumType.ORDINAL)
    @Column(name = "seller_type", nullable = false)
    private SellerType sellerType = SellerType.STUDENT;

    @Enumerated(EnumType.ORDINAL)
    @Column(nullable = false)
    private BookStatus status = BookStatus.ON_SALE;

    @Column(name = "view_count", nullable = false)
    private Integer viewCount = 0;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}