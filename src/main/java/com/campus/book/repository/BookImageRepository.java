package com.campus.book.repository;

import com.campus.book.entity.BookImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookImageRepository extends JpaRepository<BookImage, Long> {
    List<BookImage> findByBookIdOrderBySortOrderAsc(Long bookId);

    void deleteByBookId(Long bookId);
}