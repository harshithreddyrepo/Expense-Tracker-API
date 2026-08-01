package com.diligent.expenseTracker.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Schema(description = "Represents an expense record")
@Entity
@Table(name = "expenses")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Expense {

    @Schema(description = "Unique identifier", example = "1")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Schema(description = "Expense title", example = "Netflix Subscription")
    @NotBlank(message = "Title is required")
    @Column(nullable = false)
    private String title;

    @Schema(description = "Expense amount", example = "499.00")
    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.01", message = "Amount must be greater than 0")
    private BigDecimal amount;

    @Schema(description = "Expense category", example = "Entertainment")
    @NotBlank(message = "Category is required")
    @Column(nullable = false)
    private String category;

    @Schema(description = "Expense date", example = "2026-07-31")
    @NotNull(message = "Date is required")
    private LocalDate date;
}