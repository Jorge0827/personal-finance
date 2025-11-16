package com.jechavarria.personal_finance.controllers;

import com.jechavarria.personal_finance.config.security.CurrentUser;
import com.jechavarria.personal_finance.models.dtos.ApiResponse;
import com.jechavarria.personal_finance.models.dtos.FinancialSummaryResponse;
import com.jechavarria.personal_finance.services.AnalyticsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
@Tag(name = "Analytics", description = "Financial analytics and summary endpoints")
@SecurityRequirement(name = "bearerAuth")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    @GetMapping("/summary")
    @Operation(summary = "Get financial summary", description = "Retrieves financial summary including total income, expenses, savings, and category breakdown")
    public ResponseEntity<ApiResponse<FinancialSummaryResponse>> getFinancialSummary(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        Long userId = CurrentUser.getUserId();
        FinancialSummaryResponse response = analyticsService.getFinancialSummary(userId, startDate, endDate);
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}

