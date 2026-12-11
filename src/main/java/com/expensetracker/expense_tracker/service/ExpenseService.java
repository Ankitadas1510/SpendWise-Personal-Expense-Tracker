package com.expensetracker.expense_tracker.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.expensetracker.expense_tracker.entity.Expense;
import com.expensetracker.expense_tracker.repository.ExpenseRepository;

@Service
public class ExpenseService {

    private final ExpenseRepository repository;

    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
    }

    // Add a new expense
    public Expense addExpense(Expense expense) {
        return repository.save(expense);
    }

    // Get all expenses
    public List<Expense> getAllExpenses() {
        return repository.findAll();
    }

    // Get expense by ID
    public Expense getExpenseById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found"));
    }

    // Update an expense
    public Expense updateExpense(Long id, Expense updatedExpense) {
        Expense expense = getExpenseById(id);

        expense.setTitle(updatedExpense.getTitle());
        expense.setCategory(updatedExpense.getCategory());
        expense.setAmount(updatedExpense.getAmount());
        expense.setDate(updatedExpense.getDate());
        expense.setDescription(updatedExpense.getDescription());

        return repository.save(expense);
    }

    // Delete an expense
    public void deleteExpense(Long id) {
        Expense expense = getExpenseById(id);
        repository.delete(expense);
    }

    // Calculate total expenses
    public double getTotalExpenses() {
        return repository.findAll()
                .stream()
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    // Get expenses by category
    public List<Expense> getExpensesByCategory(String category) {
        return repository.findAll()
                .stream()
                .filter(e -> e.getCategory().equalsIgnoreCase(category))
                .toList();
    }
}
