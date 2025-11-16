package com.jechavarria.personal_finance.models.mappers;

import com.jechavarria.personal_finance.models.dtos.ExpenseRequest;
import com.jechavarria.personal_finance.models.dtos.ExpenseResponse;
import com.jechavarria.personal_finance.models.entities.Category;
import com.jechavarria.personal_finance.models.entities.Expense;
import org.springframework.stereotype.Component;

@Component
public class ExpenseMapper {

    public Expense toEntity(ExpenseRequest request, Long userId) {
        return Expense.builder()
                .amount(request.getAmount())
                .expenseDate(request.getExpenseDate())
                .description(request.getDescription())
                .categoryId(request.getCategoryId())
                .userId(userId)
                .build();
    }

    public ExpenseResponse toResponse(Expense expense, Category category) {
        return ExpenseResponse.builder()
                .id(expense.getId())
                .amount(expense.getAmount())
                .expenseDate(expense.getExpenseDate())
                .description(expense.getDescription())
                .categoryId(expense.getCategoryId())
                .categoryName(category != null ? category.getName() : null)
                .createdAt(expense.getCreatedAt())
                .updatedAt(expense.getUpdatedAt())
                .build();
    }

    public void updateEntityFromRequest(Expense expense, ExpenseRequest request) {
        expense.setAmount(request.getAmount());
        expense.setExpenseDate(request.getExpenseDate());
        expense.setDescription(request.getDescription());
        expense.setCategoryId(request.getCategoryId());
    }
}

