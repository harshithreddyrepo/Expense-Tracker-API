package com.diligent.expenseTracker.controller;

import com.diligent.expenseTracker.entity.Expense;
import com.diligent.expenseTracker.service.ExpenseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/expenses")
@RequiredArgsConstructor
@Tag(
        name = "Expense Management",
        description = "REST APIs for creating, retrieving, filtering, calculating, and deleting personal expenses."
)
public class ExpenseController {

    private final ExpenseService expenseService;

    @Operation(
            summary = "Create a new expense",
            description = "Creates and stores a new expense record in the database."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Expense created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid expense data provided")
    })
    @PostMapping
    public ResponseEntity<Expense> addExpense(@Valid @RequestBody Expense expense) {

        Expense savedExpense = expenseService.addExpense(expense);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedExpense);
    }

    @Operation(
            summary = "Retrieve expenses",
            description = """
            Returns all expenses.
            If the optional 'category' query parameter is provided,
            only expenses belonging to that category are returned.
            """
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Expenses retrieved successfully")
    })
    @GetMapping
    public ResponseEntity<List<Expense>> getExpenses(
            @Parameter(
                    description = "Category used to filter expenses",
                    example = "Food",
                    required = false
            )
            @RequestParam(required = false) String category) {

        if (category == null || category.isBlank()) {
            return ResponseEntity.ok(expenseService.getAllExpenses());
        }

        return ResponseEntity.ok(
                expenseService.getExpensesByCategory(category));
    }

    @Operation(
            summary = "Calculate total expenses",
            description = """
            Calculates the total amount spent.
            If a category is provided, the total is calculated
            only for expenses in that category.
            """
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Total calculated successfully")
    })
    @GetMapping("/total")
    public ResponseEntity<BigDecimal> getTotalExpenses(
            @Parameter(
                    description = "Category used to filter expenses",
                    example = "Food",
                    required = false
            )
            @RequestParam(required = false) String category) {

        if (category == null || category.isBlank()) {
            return ResponseEntity.ok(expenseService.getTotalExpenses());
        }

        return ResponseEntity.ok(
                expenseService.getTotalExpensesByCategory(category));
    }

    @Operation(
            summary = "Delete an expense",
            description = "Deletes an expense using its unique identifier."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Expense deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Expense not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(
            @Parameter(
                    description = "Unique ID of the expense to delete",
                    example = "1"
            )
            @PathVariable Long id) {

        expenseService.deleteExpense(id);

        return ResponseEntity.noContent().build();
    }
}
