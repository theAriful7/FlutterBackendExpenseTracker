package com.example.MyExpenseTracker.service;

import com.example.MyExpenseTracker.dtos.requestdto.TransactionRequestDto;
import com.example.MyExpenseTracker.dtos.responsedto.TransactionResponseDto;

import java.util.List;

public interface TransactionService {

    TransactionResponseDto createTransaction(TransactionRequestDto dto);

    TransactionResponseDto getTransactionById(Long id);

    List<TransactionResponseDto> getAllTransactions(Long userId);

    List<TransactionResponseDto> getTransactionsByCategory(Long userId, Long categoryId);

    List<TransactionResponseDto> getMonthlyTransactions(Long userId, int month, int year);

    Double getTotalAmountByCategory(Long userId, Long categoryId);

    Double getTotalIncome(Long userId);

    Double getTotalExpense(Long userId);

    void deleteTransaction(Long id);
}
