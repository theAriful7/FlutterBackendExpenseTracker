package com.example.MyExpenseTracker.dtos.requestdto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BudgetRequestDto {
    private String name; // Shopping, Tour, Food
    private BigDecimal limitAmount;
    private Long categoryId; // Budget belongs to this category
    private Long userId;
}
