package com.jechavarria.personal_finance.services;

import com.jechavarria.personal_finance.models.dtos.IncomeRequest;
import com.jechavarria.personal_finance.models.dtos.IncomeResponse;
import com.jechavarria.personal_finance.models.entities.Income;
import com.jechavarria.personal_finance.models.mappers.IncomeMapper;
import com.jechavarria.personal_finance.repositories.IncomeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class IncomeService {

    private final IncomeRepository incomeRepository;
    private final IncomeMapper incomeMapper;

    @Transactional
    public IncomeResponse createIncome(IncomeRequest request, Long userId) {
        Income income = incomeMapper.toEntity(request, userId);
        income = incomeRepository.save(income);

        return incomeMapper.toResponse(income);
    }

    public List<IncomeResponse> getAllIncomes(Long userId) {
        return incomeRepository.findByUserId(userId)
                .stream()
                .map(incomeMapper::toResponse)
                .collect(Collectors.toList());
    }

    public IncomeResponse getIncomeById(Long id, Long userId) {
        Income income = incomeRepository.findById(id)
                .filter(i -> i.getUserId().equals(userId))
                .orElseThrow(() -> new RuntimeException("Ingreso no encontrado"));
        return incomeMapper.toResponse(income);
    }

    @Transactional
    public IncomeResponse updateIncome(Long id, IncomeRequest request, Long userId) {
        Income income = incomeRepository.findById(id)
                .filter(i -> i.getUserId().equals(userId))
                .orElseThrow(() -> new RuntimeException("Ingreso no encontrado"));

        incomeMapper.updateEntityFromRequest(income, request);
        income = incomeRepository.save(income);

        return incomeMapper.toResponse(income);
    }

    @Transactional
    public void deleteIncome(Long id, Long userId) {
        Income income = incomeRepository.findById(id)
                .filter(i -> i.getUserId().equals(userId))
                .orElseThrow(() -> new RuntimeException("Ingreso no encontrado"));
        incomeRepository.delete(income);
    }
}

