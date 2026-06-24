package com.expense.main.controller;

import com.expense.main.model.ExpenseData;
import com.expense.main.service.ServiceInterface;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Expense")
public class ExpenseController {
    private final ServiceInterface service;
    public ExpenseController(ServiceInterface service) {
        this.service = service;
    }
    @PostMapping
    public ResponseEntity<ExpenseData> addExpense(@RequestBody ExpenseData expenseData) {
     ExpenseData add = service.createExpense(expenseData);
     return ResponseEntity.ok(add);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ExpenseData> getExpense(@PathVariable int id){
        ExpenseData find = service.getExpenseDataById(id);
        return ResponseEntity.ok(find);
    }
    @GetMapping
    public ResponseEntity<List<ExpenseData>> getAllExpense(){
        return ResponseEntity.ok(service.getAllExpense());
    }
    @PutMapping("/{id}")
    public ResponseEntity<ExpenseData> updateExpense(@PathVariable int  id,@RequestBody ExpenseData expenseData) {
      ExpenseData update = service.updateExpense(id, expenseData);
      return  ResponseEntity.ok(update);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ExpenseData> deleteExpense(@PathVariable int id){
        service.deleteExpenseDataById(id);
        return ResponseEntity.ok().build();
    }
}
