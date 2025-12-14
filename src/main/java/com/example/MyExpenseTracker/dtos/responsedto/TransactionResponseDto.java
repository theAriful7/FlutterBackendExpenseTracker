package com.example.MyExpenseTracker.dtos.responsedto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionResponseDto {
    private Long id;
    private BigDecimal amount;
    private String note;
    private LocalDate date;
    private String userName;
    private String categoryName;
    private String type;
}
