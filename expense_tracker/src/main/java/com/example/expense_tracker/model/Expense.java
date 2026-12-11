package com.example.expense_tracker.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="expense")

public class Expense {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(min=2, max=50, message="character size=2-50")
    private String title;

    @NotNull(message="please fill amount")
    private double amount;

    @NotNull(message="please fill date")
    private LocalDate expenseDate;

    public Expense(){}

    public Expense(String title, double amount, LocalDate expenseDate){
        this.title=title;
        this.amount=amount;
        this.expenseDate=expenseDate;
    }
    public Long getId(){
        return id;
    }
    public String getTitle(){
        return title;
    }
    public void setTitle(String title){
        this.title=title;
    }
    public Double getAmount(){
        return amount;
    }
    public void setAmount(double amount){
        this.amount=amount;
    }
    public LocalDate getExpenseDate(){
        return expenseDate;
    }
    public void setExpenseDate(LocalDate expenseDate){
        this.expenseDate=expenseDate;
    }

}
