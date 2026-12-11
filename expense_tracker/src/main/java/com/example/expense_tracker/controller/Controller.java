package com.example.expense_tracker.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.expense_tracker.model.Expense;
import com.example.expense_tracker.service.ExpenseService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/expense")
public class Controller {

    private final ExpenseService expenseService;

    public Controller(ExpenseService expenseService){
        this.expenseService=expenseService;
    }

    @PostMapping
    public Expense addExpense(@Valid @RequestBody Expense expense){
        return expenseService.CreateExpense(expense);   
    }

    @GetMapping
    public List<Expense> getAllExpense(){
        return expenseService.getAllExpense();
    }

    @GetMapping("/{total}")
    public double getTotalExpense(){
        return expenseService.getTotalExpense();
    }

    @PutMapping("/{id}")
    public Expense updateExpense(@PathVariable Long id, @Valid @RequestBody Expense expense)throws Exception{
        return expenseService.updateExpense(id, expense);
    }

    @DeleteMapping("/{id}")
    public String deleteExpense(@PathVariable Long id)throws Exception{
        expenseService.deleteExpense(id);
        return "Expense Deleted(ID: "+ id +")";
    }
}
