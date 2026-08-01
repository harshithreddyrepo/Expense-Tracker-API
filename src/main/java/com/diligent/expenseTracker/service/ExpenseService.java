package com.diligent.expenseTracker.service;

import com.diligent.expenseTracker.entity.Expense;

import java.math.BigDecimal;
import java.util.List;

public interface ExpenseService {

    Expense addExpense(Expense expense);

    List<Expense> getAllExpenses();

    List<Expense> getExpensesByCategory(String category);

    BigDecimal getTotalExpenses();

    BigDecimal getTotalExpensesByCategory(String category);

    void deleteExpense(Long id);

}
