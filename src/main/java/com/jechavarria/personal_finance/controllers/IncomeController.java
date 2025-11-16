package com.jechavarria.personal_finance.controllers;

import com.jechavarria.personal_finance.config.security.CurrentUser;
import com.jechavarria.personal_finance.models.dtos.ApiResponse;
import com.jechavarria.personal_finance.models.dtos.IncomeRequest;
import com.jechavarria.personal_finance.models.dtos.IncomeResponse;
import com.jechavarria.personal_finance.services.IncomeService;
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
@RequestMapping("/api/incomes")
@RequiredArgsConstructor
@Tag(name = "Incomes", description = "Income management endpoints")
@SecurityRequirement(name = "bearerAuth")
public class IncomeController {

    private final IncomeService incomeService;

    @PostMapping
    @Operation(summary = "Create a new income", description = "Creates a new income record for the authenticated user")
    public ResponseEntity<ApiResponse<IncomeResponse>> createIncome(@Valid @RequestBody IncomeRequest request) {
        try {
            Long userId = CurrentUser.getUserId();
            IncomeResponse response = incomeService.createIncome(request, userId);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success("Income created successfully", response));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @GetMapping
    @Operation(summary = "Get all incomes", description = "Retrieves all income records for the authenticated user")
    public ResponseEntity<ApiResponse<List<IncomeResponse>>> getAllIncomes() {
        Long userId = CurrentUser.getUserId();
        List<IncomeResponse> incomes = incomeService.getAllIncomes(userId);
        return ResponseEntity.ok(ApiResponse.success(incomes));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get income by ID", description = "Retrieves a specific income record by ID")
    public ResponseEntity<ApiResponse<IncomeResponse>> getIncomeById(@PathVariable Long id) {
        try {
            Long userId = CurrentUser.getUserId();
            IncomeResponse response = incomeService.getIncomeById(id, userId);
            return ResponseEntity.ok(ApiResponse.success(response));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update income", description = "Updates an existing income record")
    public ResponseEntity<ApiResponse<IncomeResponse>> updateIncome(
            @PathVariable Long id,
            @Valid @RequestBody IncomeRequest request) {
        try {
            Long userId = CurrentUser.getUserId();
            IncomeResponse response = incomeService.updateIncome(id, request, userId);
            return ResponseEntity.ok(ApiResponse.success("Income updated successfully", response));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete income", description = "Deletes an income record by ID")
    public ResponseEntity<ApiResponse<Void>> deleteIncome(@PathVariable Long id) {
        try {
            Long userId = CurrentUser.getUserId();
            incomeService.deleteIncome(id, userId);
            return ResponseEntity.ok(ApiResponse.success("Income deleted successfully", null));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}

