package com.jechavarria.personal_finance.repositories;

import com.jechavarria.personal_finance.models.entities.UnexpectedExpense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface UnexpectedExpenseRepository extends JpaRepository<UnexpectedExpense, Long> {
    List<UnexpectedExpense> findByUserId(Long userId);
    List<UnexpectedExpense> findByUserIdAndExpenseDateBetween(Long userId, LocalDate startDate, LocalDate endDate);
    
    @Query("SELECT COALESCE(SUM(ue.amount), 0) FROM UnexpectedExpense ue WHERE ue.userId = :userId AND ue.expenseDate BETWEEN :startDate AND :endDate")
    BigDecimal sumAmountByUserIdAndDateRange(@Param("userId") Long userId, 
                                             @Param("startDate") LocalDate startDate, 
                                             @Param("endDate") LocalDate endDate);
}

