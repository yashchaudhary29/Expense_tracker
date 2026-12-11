package com.example.expense_tracker.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.expense_tracker.model.Expense;
import com.example.expense_tracker.repository.ExpenseRepository;

@Service
public class ExpenseService {
    
    private final ExpenseRepository expenseRepository;
    public ExpenseService(ExpenseRepository expenseRepository){
        this.expenseRepository=expenseRepository;
    }
    public Expense CreateExpense(Expense expense){
        expense.setTitle(expense.getTitle().trim());
        return expenseRepository.save(expense);
    }
    public List<Expense> getAllExpense(){
        return expenseRepository.findAll();
    }
    public Expense getExpenseById(Long id)throws Exception{
        return expenseRepository.findById(id)
        .orElseThrow(()-> new Exception("Expense not found id: "+ id));

    }

    public Expense updateExpense(Long id, Expense updateExpense)throws Exception{
        Expense exist= getExpenseById(id);
        exist.setTitle(updateExpense.getTitle().trim());
        exist.setAmount(updateExpense.getAmount());
        exist.setExpenseDate(updateExpense.getExpenseDate());
        return expenseRepository.save(exist);
    }

    public void deleteExpense(Long id)throws Exception{
        Expense exist=getExpenseById(id);
        expenseRepository.delete(exist);
    }
    public double getTotalExpense(){
        return expenseRepository.findAll().stream().mapToDouble(Expense::getAmount).sum();
    }
}
