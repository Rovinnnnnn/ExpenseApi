package com.expense.main.service;

import com.expense.main.UserModel.UserData;
import com.expense.main.UserRepository.UserRepository;
import com.expense.main.model.ExpenseData;
import com.expense.main.repository.ExpenseRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceImp implements ServiceInterface{
     private final ExpenseRepository repo;
     private final UserRepository user;
     public ServiceImp(ExpenseRepository repo, UserRepository user) {
        this.repo = repo;
        this.user = user;
    }
    @Override
    public ExpenseData createExpense(ExpenseData expenseData) {
         String email = SecurityContextHolder.getContext().getAuthentication().getName();
        System.out.println("Logged in as: " + email);
         UserData found = user.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
         expenseData.setUser(found);

         return repo.save(expenseData);
    }
    @Override
    public List<ExpenseData> getAllExpense() {
         String email = SecurityContextHolder.getContext().getAuthentication().getName();
         UserData found = user.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        return repo.findByUser(found);
    }
    @Override
    public ExpenseData getExpenseDataById(int id) {
         return repo.findById(id).orElseThrow(() -> new RuntimeException("Post not found"));
    }
    @Override
    public ExpenseData updateExpense(int id, ExpenseData expenseData) {
         String email =  SecurityContextHolder.getContext().getAuthentication().getName();
         ExpenseData existing = repo.findById(id).orElseThrow(() -> new RuntimeException("ID not found"));
         if(!existing.getUser().getEmail().equals(email)) {
             throw new RuntimeException("Unauthorized: You do not own this expense record.");
         }
         existing.setDescription(expenseData.getDescription());
         existing.setCategory(expenseData.getCategory());
         existing.setAmount(expenseData.getAmount());
         existing.setLocalDate(expenseData.getLocalDate());
         return repo.save(existing);
    }
    @Override
    public void deleteExpenseDataById(int id) {
         String email =  SecurityContextHolder.getContext().getAuthentication().getName();
         ExpenseData existing = repo.findById(id).orElseThrow(() -> new RuntimeException("ID not found"));
         if(!existing.getUser().getEmail().equals(email)) {
             throw new RuntimeException("Unauthorized: You do not own this expense record.");
         }
     repo.deleteById(id);
    }

}
