package com.expense.main.UserModel;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Data
public class UserData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(unique = true, nullable = false)
    @NotBlank(message = "Email is Required")
    @Email(message = "email must be valid")
    private String email;
    @NotBlank(message = "Password is required")
    @Size(min = 4 , message = "Password must be at least 4 character")
    private String password;
}
