package com.example.MyExpenseTracker.dtos.responsedto;

import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BudgetResponseDto {
    private Long id;
    private String name;
    private BigDecimal limitAmount;
    private BigDecimal usedAmount; // Calculated in service
    private BigDecimal remainingAmount; // limitAmount - usedAmount
    private String categoryName;
}