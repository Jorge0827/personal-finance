package com.jechavarria.personal_finance.services;

import com.jechavarria.personal_finance.models.dtos.ExpenseRequest;
import com.jechavarria.personal_finance.models.dtos.ExpenseResponse;
import com.jechavarria.personal_finance.models.entities.Category;
import com.jechavarria.personal_finance.models.entities.Expense;
import com.jechavarria.personal_finance.models.mappers.ExpenseMapper;
import com.jechavarria.personal_finance.repositories.CategoryRepository;
import com.jechavarria.personal_finance.repositories.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final CategoryRepository categoryRepository;
    private final ExpenseMapper expenseMapper;

    @Transactional
    public ExpenseResponse createExpense(ExpenseRequest request, Long userId) {
        // Verificar si la categoría existe y pertenece al usuario
        Category category = categoryRepository.findByIdAndUserId(request.getCategoryId(), userId)
                .orElseThrow(() -> new RuntimeException("La categoría con ID " + request.getCategoryId() + " no existe para tu usuario"));

        Expense expense = expenseMapper.toEntity(request, userId);
        expense = expenseRepository.save(expense);

        return expenseMapper.toResponse(expense, category);
    }

    public List<ExpenseResponse> getAllExpenses(Long userId) {
        return expenseRepository.findByUserId(userId)
                .stream()
                .map(e -> {
                    Category category = categoryRepository.findById(e.getCategoryId()).orElse(null);
                    return expenseMapper.toResponse(e, category);
                })
                .collect(Collectors.toList());
    }

    public ExpenseResponse getExpenseById(Long id, Long userId) {
        Expense expense = expenseRepository.findById(id)
                .filter(e -> e.getUserId().equals(userId))
                .orElseThrow(() -> new RuntimeException("Gasto no encontrado"));
        
        Category category = categoryRepository.findById(expense.getCategoryId()).orElse(null);
        return expenseMapper.toResponse(expense, category);
    }

    @Transactional
    public ExpenseResponse updateExpense(Long id, ExpenseRequest request, Long userId) {
        Expense expense = expenseRepository.findById(id)
                .filter(e -> e.getUserId().equals(userId))
                .orElseThrow(() -> new RuntimeException("Gasto no encontrado"));

        // Verificar si la categoría existe y pertenece al usuario
        Category category = categoryRepository.findByIdAndUserId(request.getCategoryId(), userId)
                .orElseThrow(() -> new RuntimeException("La categoría con ID " + request.getCategoryId() + " no existe para tu usuario"));

        expenseMapper.updateEntityFromRequest(expense, request);
        expense = expenseRepository.save(expense);

        return expenseMapper.toResponse(expense, category);
    }

    @Transactional
    public void deleteExpense(Long id, Long userId) {
        Expense expense = expenseRepository.findById(id)
                .filter(e -> e.getUserId().equals(userId))
                .orElseThrow(() -> new RuntimeException("Gasto no encontrado"));
        expenseRepository.delete(expense);
    }
}

