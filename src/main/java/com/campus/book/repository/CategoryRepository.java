package com.campus.book.repository;

import com.campus.book.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findByStatusOrderBySortOrderAsc(Integer status);
    List<Category> findByParentIdAndStatusOrderBySortOrderAsc(Long parentId, Integer status);
}