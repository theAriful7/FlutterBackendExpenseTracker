package com.example.MyExpenseTracker.service;

import com.example.MyExpenseTracker.dtos.requestdto.BudgetRequestDto;
import com.example.MyExpenseTracker.dtos.responsedto.BudgetResponseDto;

import java.util.List;

public interface BudgetService {

    BudgetResponseDto createBudget(BudgetRequestDto dto);

    BudgetResponseDto getBudgetById(Long id);

    List<BudgetResponseDto> getAllBudgets(Long userId);

    BudgetResponseDto updateBudget(Long id, BudgetRequestDto dto);

    void deleteBudget(Long id);

    Double getUsedAmount(Long budgetId);

    Double getRemainingAmount(Long budgetId);


}
