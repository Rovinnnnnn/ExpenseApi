package com.expense.main.UserRepository;

import com.expense.main.UserModel.UserData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserData,Integer>{
 Optional<UserData> findByEmail(String email);

}
