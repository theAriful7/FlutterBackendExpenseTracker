package com.example.MyExpenseTracker.dtos.requestdto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionRequestDto {
    private BigDecimal amount;
    private String note;
    private LocalDate date;
    private Long userId;
    private Long categoryId;
    private String type;
}
