package com.expense.main.model;

import com.expense.main.UserModel.UserData;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
public class ExpenseData {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private int id;
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserData user;
    private String description;
    private double amount;
    @Enumerated(EnumType.STRING)
    private Category category;
    private Date localDate;

}
