package com.example.MyExpenseTracker.repository;

import com.example.MyExpenseTracker.model.Budget;
import com.example.MyExpenseTracker.model.CategoryType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BudgetRepository extends JpaRepository<Budget, Long> {

    List<Budget> findByUserId(Long userId);

    List<Budget> findByUserIdAndType(Long userId, CategoryType type);

    // Check if user already has a budget for a category
    @Query("SELECT b FROM Budget b WHERE b.user.id = :userId AND b.category.id = :categoryId")
    Budget findByUserAndCategory(Long userId, Long categoryId);

    // Monthly category total expense (for comparison)
    @Query("SELECT SUM(t.amount) FROM Transaction t WHERE t.category.id = :categoryId AND t.type = 'EXPENSE' AND MONTH(t.date) = :month AND YEAR(t.date) = :year")
    Double getMonthlyExpenseForCategory(Long categoryId, int month, int year);
}
