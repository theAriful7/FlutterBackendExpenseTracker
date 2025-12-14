package com.example.MyExpenseTracker.dtos.requestdto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryRequestDto {
    private String name;
    private String type; // INCOME / EXPENSE
}