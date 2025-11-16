package com.jechavarria.personal_finance.models.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FinancialSummaryResponse {
    private BigDecimal totalIncome;
    private BigDecimal totalExpenses;
    private BigDecimal totalUnexpectedExpenses;
    private BigDecimal totalSavings;
    private List<CategoryExpenseSummary> categoryExpenses;
    private String period;
}

