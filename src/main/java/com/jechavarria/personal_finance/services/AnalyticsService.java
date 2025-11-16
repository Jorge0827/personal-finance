package com.jechavarria.personal_finance.services;

import com.jechavarria.personal_finance.models.dtos.CategoryExpenseSummary;
import com.jechavarria.personal_finance.models.dtos.FinancialSummaryResponse;
import com.jechavarria.personal_finance.repositories.ExpenseRepository;
import com.jechavarria.personal_finance.repositories.IncomeRepository;
import com.jechavarria.personal_finance.repositories.UnexpectedExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final IncomeRepository incomeRepository;
    private final ExpenseRepository expenseRepository;
    private final UnexpectedExpenseRepository unexpectedExpenseRepository;

    public FinancialSummaryResponse getFinancialSummary(Long userId, LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            LocalDate now = LocalDate.now();
            startDate = now.withDayOfMonth(1);
            endDate = now;
        }

        BigDecimal totalIncome = incomeRepository.sumAmountByUserIdAndDateRange(userId, startDate, endDate);
        BigDecimal totalExpenses = expenseRepository.sumAmountByUserIdAndDateRange(userId, startDate, endDate);
        BigDecimal totalUnexpectedExpenses = unexpectedExpenseRepository.sumAmountByUserIdAndDateRange(userId, startDate, endDate);
        BigDecimal totalSavings = totalIncome.subtract(totalExpenses).subtract(totalUnexpectedExpenses);

        List<Object[]> categoryExpenseData = expenseRepository.findCategoryExpenseSummary(userId, startDate, endDate);
        List<CategoryExpenseSummary> categoryExpenses = categoryExpenseData.stream()
                .map(data -> {
                    Long categoryId = ((Number) data[0]).longValue();
                    String categoryName = (String) data[1];
                    BigDecimal total = (BigDecimal) data[2];
                    Long count = ((Number) data[3]).longValue();
                    
                    BigDecimal percentage = BigDecimal.ZERO;
                    if (totalExpenses.compareTo(BigDecimal.ZERO) > 0) {
                        percentage = total.divide(totalExpenses, 4, RoundingMode.HALF_UP)
                                .multiply(BigDecimal.valueOf(100))
                                .setScale(2, RoundingMode.HALF_UP);
                    }

                    return CategoryExpenseSummary.builder()
                            .categoryId(categoryId)
                            .categoryName(categoryName)
                            .totalAmount(total)
                            .expenseCount(count)
                            .percentage(percentage)
                            .build();
                })
                .collect(Collectors.toList());

        String period = startDate + " to " + endDate;

        return FinancialSummaryResponse.builder()
                .totalIncome(totalIncome)
                .totalExpenses(totalExpenses)
                .totalUnexpectedExpenses(totalUnexpectedExpenses)
                .totalSavings(totalSavings)
                .categoryExpenses(categoryExpenses)
                .period(period)
                .build();
    }
}

