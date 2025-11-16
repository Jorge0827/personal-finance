package com.jechavarria.personal_finance.services;

import com.jechavarria.personal_finance.models.dtos.UnexpectedExpenseRequest;
import com.jechavarria.personal_finance.models.dtos.UnexpectedExpenseResponse;
import com.jechavarria.personal_finance.models.entities.UnexpectedExpense;
import com.jechavarria.personal_finance.models.mappers.UnexpectedExpenseMapper;
import com.jechavarria.personal_finance.repositories.UnexpectedExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UnexpectedExpenseService {

    private final UnexpectedExpenseRepository unexpectedExpenseRepository;
    private final UnexpectedExpenseMapper unexpectedExpenseMapper;

    @Transactional
    public UnexpectedExpenseResponse createUnexpectedExpense(UnexpectedExpenseRequest request, Long userId) {
        UnexpectedExpense unexpectedExpense = unexpectedExpenseMapper.toEntity(request, userId);
        unexpectedExpense = unexpectedExpenseRepository.save(unexpectedExpense);

        return unexpectedExpenseMapper.toResponse(unexpectedExpense);
    }

    public List<UnexpectedExpenseResponse> getAllUnexpectedExpenses(Long userId) {
        return unexpectedExpenseRepository.findByUserId(userId)
                .stream()
                .map(unexpectedExpenseMapper::toResponse)
                .collect(Collectors.toList());
    }

    public UnexpectedExpenseResponse getUnexpectedExpenseById(Long id, Long userId) {
        UnexpectedExpense unexpectedExpense = unexpectedExpenseRepository.findById(id)
                .filter(ue -> ue.getUserId().equals(userId))
                .orElseThrow(() -> new RuntimeException("Gasto imprevisto no encontrado"));
        return unexpectedExpenseMapper.toResponse(unexpectedExpense);
    }

    @Transactional
    public UnexpectedExpenseResponse updateUnexpectedExpense(Long id, UnexpectedExpenseRequest request, Long userId) {
        UnexpectedExpense unexpectedExpense = unexpectedExpenseRepository.findById(id)
                .filter(ue -> ue.getUserId().equals(userId))
                .orElseThrow(() -> new RuntimeException("Gasto imprevisto no encontrado"));

        unexpectedExpenseMapper.updateEntityFromRequest(unexpectedExpense, request);
        unexpectedExpense = unexpectedExpenseRepository.save(unexpectedExpense);

        return unexpectedExpenseMapper.toResponse(unexpectedExpense);
    }

    @Transactional
    public void deleteUnexpectedExpense(Long id, Long userId) {
        UnexpectedExpense unexpectedExpense = unexpectedExpenseRepository.findById(id)
                .filter(ue -> ue.getUserId().equals(userId))
                .orElseThrow(() -> new RuntimeException("Gasto imprevisto no encontrado"));
        unexpectedExpenseRepository.delete(unexpectedExpense);
    }
}

