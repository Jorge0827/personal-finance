package com.jechavarria.personal_finance.models.mappers;

import com.jechavarria.personal_finance.models.dtos.IncomeRequest;
import com.jechavarria.personal_finance.models.dtos.IncomeResponse;
import com.jechavarria.personal_finance.models.entities.Income;
import org.springframework.stereotype.Component;

@Component
public class IncomeMapper {

    public Income toEntity(IncomeRequest request, Long userId) {
        return Income.builder()
                .amount(request.getAmount())
                .incomeDate(request.getIncomeDate())
                .description(request.getDescription())
                .userId(userId)
                .build();
    }

    public IncomeResponse toResponse(Income income) {
        return IncomeResponse.builder()
                .id(income.getId())
                .amount(income.getAmount())
                .incomeDate(income.getIncomeDate())
                .description(income.getDescription())
                .createdAt(income.getCreatedAt())
                .updatedAt(income.getUpdatedAt())
                .build();
    }

    public void updateEntityFromRequest(Income income, IncomeRequest request) {
        income.setAmount(request.getAmount());
        income.setIncomeDate(request.getIncomeDate());
        income.setDescription(request.getDescription());
    }
}

