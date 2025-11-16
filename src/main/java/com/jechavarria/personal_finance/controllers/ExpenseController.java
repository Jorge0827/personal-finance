package com.jechavarria.personal_finance.controllers;

import com.jechavarria.personal_finance.config.security.CurrentUser;
import com.jechavarria.personal_finance.models.dtos.ApiResponse;
import com.jechavarria.personal_finance.models.dtos.ExpenseRequest;
import com.jechavarria.personal_finance.models.dtos.ExpenseResponse;
import com.jechavarria.personal_finance.services.ExpenseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
@Tag(name = "Expenses", description = "Expense management endpoints")
@SecurityRequirement(name = "bearerAuth")
public class ExpenseController {

    private final ExpenseService expenseService;

    @PostMapping
    @Operation(summary = "Create a new expense", description = "Creates a new expense record for the authenticated user")
    public ResponseEntity<ApiResponse<ExpenseResponse>> createExpense(@Valid @RequestBody ExpenseRequest request) {
        try {
            Long userId = CurrentUser.getUserId();
            ExpenseResponse response = expenseService.createExpense(request, userId);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success("Expense created successfully", response));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @GetMapping
    @Operation(summary = "Get all expenses", description = "Retrieves all expense records for the authenticated user")
    public ResponseEntity<ApiResponse<List<ExpenseResponse>>> getAllExpenses() {
        Long userId = CurrentUser.getUserId();
        List<ExpenseResponse> expenses = expenseService.getAllExpenses(userId);
        return ResponseEntity.ok(ApiResponse.success(expenses));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get expense by ID", description = "Retrieves a specific expense record by ID")
    public ResponseEntity<ApiResponse<ExpenseResponse>> getExpenseById(@PathVariable Long id) {
        try {
            Long userId = CurrentUser.getUserId();
            ExpenseResponse response = expenseService.getExpenseById(id, userId);
            return ResponseEntity.ok(ApiResponse.success(response));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update expense", description = "Updates an existing expense record")
    public ResponseEntity<ApiResponse<ExpenseResponse>> updateExpense(
            @PathVariable Long id,
            @Valid @RequestBody ExpenseRequest request) {
        try {
            Long userId = CurrentUser.getUserId();
            ExpenseResponse response = expenseService.updateExpense(id, request, userId);
            return ResponseEntity.ok(ApiResponse.success("Expense updated successfully", response));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete expense", description = "Deletes an expense record by ID")
    public ResponseEntity<ApiResponse<Void>> deleteExpense(@PathVariable Long id) {
        try {
            Long userId = CurrentUser.getUserId();
            expenseService.deleteExpense(id, userId);
            return ResponseEntity.ok(ApiResponse.success("Expense deleted successfully", null));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}

