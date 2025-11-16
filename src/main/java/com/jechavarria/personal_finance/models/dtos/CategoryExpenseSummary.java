package com.jechavarria.personal_finance.models.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryExpenseSummary {
    private Long categoryId;
    private String categoryName;
    private BigDecimal totalAmount;
    private Long expenseCount;
    private BigDecimal percentage;
}

