package com.example.MyExpenseTracker.repository;

import com.example.MyExpenseTracker.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByUserId(Long userId);

    List<Transaction> findByCategoryId(Long categoryId);

    @Query("SELECT SUM(t.amount) FROM Transaction t WHERE t.user.id = :userId AND t.category.type = 'INCOME'")
    Double getTotalIncome(Long userId);

    @Query("SELECT SUM(t.amount) FROM Transaction t WHERE t.user.id = :userId AND t.category.type = 'EXPENSE'")
    Double getTotalExpense(Long userId);

    @Query("SELECT SUM(t.amount) FROM Transaction t WHERE t.user.id = :userId AND t.category.id = :categoryId")
    Double getTotalByCategory(Long userId, Long categoryId);

    @Query("SELECT t FROM Transaction t WHERE t.user.id = :userId AND MONTH(t.date) = :month AND YEAR(t.date) = :year")
    List<Transaction> getMonthlyTransactions(Long userId, int month, int year);

    @Query("SELECT t FROM Transaction t WHERE t.user.id = :userId AND LOWER(t.note) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Transaction> searchByNote(Long userId, String keyword);
}