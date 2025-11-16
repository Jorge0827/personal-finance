package com.jechavarria.personal_finance.models.mappers;

import com.jechavarria.personal_finance.models.dtos.UnexpectedExpenseRequest;
import com.jechavarria.personal_finance.models.dtos.UnexpectedExpenseResponse;
import com.jechavarria.personal_finance.models.entities.UnexpectedExpense;
import org.springframework.stereotype.Component;

@Component
public class UnexpectedExpenseMapper {

    public UnexpectedExpense toEntity(UnexpectedExpenseRequest request, Long userId) {
        return UnexpectedExpense.builder()
                .amount(request.getAmount())
                .expenseDate(request.getExpenseDate())
                .description(request.getDescription())
                .userId(userId)
                .build();
    }

    public UnexpectedExpenseResponse toResponse(UnexpectedExpense unexpectedExpense) {
        return UnexpectedExpenseResponse.builder()
                .id(unexpectedExpense.getId())
                .amount(unexpectedExpense.getAmount())
                .expenseDate(unexpectedExpense.getExpenseDate())
                .description(unexpectedExpense.getDescription())
                .createdAt(unexpectedExpense.getCreatedAt())
                .updatedAt(unexpectedExpense.getUpdatedAt())
                .build();
    }

    public void updateEntityFromRequest(UnexpectedExpense unexpectedExpense, UnexpectedExpenseRequest request) {
        unexpectedExpense.setAmount(request.getAmount());
        unexpectedExpense.setExpenseDate(request.getExpenseDate());
        unexpectedExpense.setDescription(request.getDescription());
    }
}

