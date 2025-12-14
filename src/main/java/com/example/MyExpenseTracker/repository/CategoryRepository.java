package com.example.MyExpenseTracker.repository;

import com.example.MyExpenseTracker.model.Category;
import com.example.MyExpenseTracker.model.CategoryType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    List<Category> findByUserId(Long userId);

    List<Category> findByUserIdAndType(Long userId, CategoryType type);

    @Query("SELECT c FROM Category c WHERE c.user.id = :userId AND LOWER(c.name) = LOWER(:name)")
    Category findByNameAndUser(Long userId, String name);
}