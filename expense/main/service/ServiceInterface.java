package com.expense.main.service;

import com.expense.main.model.ExpenseData;

import java.util.List;

public interface ServiceInterface {
    ExpenseData createExpense(ExpenseData expenseData);
    List<ExpenseData> getAllExpense();
    ExpenseData getExpenseDataById(int id);
    ExpenseData updateExpense(int id, ExpenseData expenseData);
    void deleteExpenseDataById(int id);
}
