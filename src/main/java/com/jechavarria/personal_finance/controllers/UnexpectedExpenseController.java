package com.jechavarria.personal_finance.controllers;

import com.jechavarria.personal_finance.config.security.CurrentUser;
import com.jechavarria.personal_finance.models.dtos.ApiResponse;
import com.jechavarria.personal_finance.models.dtos.UnexpectedExpenseRequest;
import com.jechavarria.personal_finance.models.dtos.UnexpectedExpenseResponse;
import com.jechavarria.personal_finance.services.UnexpectedExpenseService;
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
@RequestMapping("/api/unexpected-expenses")
@RequiredArgsConstructor
@Tag(name = "Unexpected Expenses", description = "Unexpected expense management endpoints")
@SecurityRequirement(name = "bearerAuth")
public class UnexpectedExpenseController {

    private final UnexpectedExpenseService unexpectedExpenseService;

    @PostMapping
    @Operation(summary = "Create a new unexpected expense", description = "Creates a new unexpected expense record for the authenticated user")
    public ResponseEntity<ApiResponse<UnexpectedExpenseResponse>> createUnexpectedExpense(
            @Valid @RequestBody UnexpectedExpenseRequest request) {
        try {
            Long userId = CurrentUser.getUserId();
            UnexpectedExpenseResponse response = unexpectedExpenseService.createUnexpectedExpense(request, userId);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success("Unexpected expense created successfully", response));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @GetMapping
    @Operation(summary = "Get all unexpected expenses", description = "Retrieves all unexpected expense records for the authenticated user")
    public ResponseEntity<ApiResponse<List<UnexpectedExpenseResponse>>> getAllUnexpectedExpenses() {
        Long userId = CurrentUser.getUserId();
        List<UnexpectedExpenseResponse> expenses = unexpectedExpenseService.getAllUnexpectedExpenses(userId);
        return ResponseEntity.ok(ApiResponse.success(expenses));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get unexpected expense by ID", description = "Retrieves a specific unexpected expense record by ID")
    public ResponseEntity<ApiResponse<UnexpectedExpenseResponse>> getUnexpectedExpenseById(@PathVariable Long id) {
        try {
            Long userId = CurrentUser.getUserId();
            UnexpectedExpenseResponse response = unexpectedExpenseService.getUnexpectedExpenseById(id, userId);
            return ResponseEntity.ok(ApiResponse.success(response));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update unexpected expense", description = "Updates an existing unexpected expense record")
    public ResponseEntity<ApiResponse<UnexpectedExpenseResponse>> updateUnexpectedExpense(
            @PathVariable Long id,
            @Valid @RequestBody UnexpectedExpenseRequest request) {
        try {
            Long userId = CurrentUser.getUserId();
            UnexpectedExpenseResponse response = unexpectedExpenseService.updateUnexpectedExpense(id, request, userId);
            return ResponseEntity.ok(ApiResponse.success("Unexpected expense updated successfully", response));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete unexpected expense", description = "Deletes an unexpected expense record by ID")
    public ResponseEntity<ApiResponse<Void>> deleteUnexpectedExpense(@PathVariable Long id) {
        try {
            Long userId = CurrentUser.getUserId();
            unexpectedExpenseService.deleteUnexpectedExpense(id, userId);
            return ResponseEntity.ok(ApiResponse.success("Unexpected expense deleted successfully", null));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}

