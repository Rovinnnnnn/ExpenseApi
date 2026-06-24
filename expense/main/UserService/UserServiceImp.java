package com.expense.main.UserService;

import com.expense.main.UserModel.UserData;
import com.expense.main.UserRepository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.expense.main.JwtUtil;
@Service
public class UserServiceImp implements UserInterface{
    private final UserRepository user;
    private final JwtUtil jwtUtil;
    public UserServiceImp(UserRepository user,JwtUtil jwtUtil) {
        this.user = user;
        this.jwtUtil = jwtUtil;
    }
    @Override
    public UserData register(UserData register) {
        BCryptPasswordEncoder pw = new BCryptPasswordEncoder();
        register.setPassword(pw.encode(register.getPassword()));
        return user.save(register);
    }
    @Override
    public String login (UserData login){
        BCryptPasswordEncoder pw = new BCryptPasswordEncoder();
        UserData save = user.findByEmail(login.getEmail()).orElseThrow(() -> new RuntimeException("User not found"));
        boolean matches = pw.matches(login.getPassword(), save.getPassword());
        if(!matches){
            throw new RuntimeException("invalid password");
        }

        return jwtUtil.generateToken(save.getEmail());
    }
}
