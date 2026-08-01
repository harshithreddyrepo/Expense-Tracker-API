package com.diligent.expenseTracker.service;

import com.diligent.expenseTracker.entity.Expense;
import com.diligent.expenseTracker.exception.ExpenseNotFoundException;
import com.diligent.expenseTracker.repository.ExpenseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExpenseServiceImplTest {

    @Mock
    private ExpenseRepository expenseRepository;

    @InjectMocks
    private ExpenseServiceImpl expenseService;

    private Expense expense;

    @BeforeEach
    void setUp() {
        expense = Expense.builder()
                .id(1L)
                .title("Netflix")
                .amount(new BigDecimal("499"))
                .category("Entertainment")
                .date(LocalDate.now())
                .build();
    }

    @Test
    void shouldAddExpense() {

        when(expenseRepository.save(expense))
                .thenReturn(expense);

        Expense saved = expenseService.addExpense(expense);

        assertNotNull(saved);
        assertEquals("Netflix", saved.getTitle());

        verify(expenseRepository).save(expense);
    }

    @Test
    void shouldReturnAllExpenses() {

        when(expenseRepository.findAll())
                .thenReturn(List.of(expense));

        List<Expense> expenses = expenseService.getAllExpenses();

        assertEquals(1, expenses.size());

        verify(expenseRepository).findAll();
    }

    @Test
    void shouldReturnExpensesByCategory() {

        when(expenseRepository.findByCategoryIgnoreCase("Entertainment"))
                .thenReturn(List.of(expense));

        List<Expense> expenses =
                expenseService.getExpensesByCategory("Entertainment");

        assertEquals(1, expenses.size());

        verify(expenseRepository)
                .findByCategoryIgnoreCase("Entertainment");
    }

    @Test
    void shouldCalculateTotalExpenses() {

        when(expenseRepository.findAll())
                .thenReturn(List.of(expense));

        BigDecimal total = expenseService.getTotalExpenses();

        assertEquals(new BigDecimal("499"), total);
    }

    @Test
    void shouldDeleteExpense() {

        when(expenseRepository.findById(1L))
                .thenReturn(Optional.of(expense));

        expenseService.deleteExpense(1L);

        verify(expenseRepository).deleteById(1L);
    }

    @Test
    void shouldThrowExceptionWhenExpenseNotFound() {

        when(expenseRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                ExpenseNotFoundException.class,
                () -> expenseService.deleteExpense(1L)
        );

        verify(expenseRepository, never()).deleteById(anyLong());
    }
}