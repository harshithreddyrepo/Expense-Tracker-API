package com.diligent.expenseTracker.controller;

import com.diligent.expenseTracker.entity.Expense;
import com.diligent.expenseTracker.service.ExpenseService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ExpenseController.class)
class ExpenseControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @MockitoBean
    ExpenseService expenseService;

    @Test
    void shouldCreateExpense() throws Exception {

        Expense expense = Expense.builder()
                .id(1L)
                .title("Coffee")
                .amount(new BigDecimal("120"))
                .category("Food")
                .date(LocalDate.now())
                .build();

        when(expenseService.addExpense(org.mockito.ArgumentMatchers.any()))
                .thenReturn(expense);

        mockMvc.perform(post("/api/v1/expenses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(expense)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Coffee"));
    }

    @Test
    void shouldReturnAllExpenses() throws Exception {

        Expense expense = Expense.builder()
                .id(1L)
                .title("Coffee")
                .amount(new BigDecimal("120"))
                .category("Food")
                .date(LocalDate.now())
                .build();

        when(expenseService.getAllExpenses())
                .thenReturn(List.of(expense));

        mockMvc.perform(get("/api/v1/expenses"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    void shouldDeleteExpense() throws Exception {

        mockMvc.perform(delete("/api/v1/expenses/1"))
                .andExpect(status().isNoContent());
    }
}