package com.example.MyExpenseTracker.dtos.responsedto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryResponseDto {
    private Long id;
    private String name;
    private String type; // INCOME / EXPENSE
}