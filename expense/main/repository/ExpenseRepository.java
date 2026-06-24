package com.expense.main.repository;

import com.expense.main.UserModel.UserData;
import com.expense.main.model.ExpenseData;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<ExpenseData, Integer> {
 List<ExpenseData> findByUser(UserData user);
}

