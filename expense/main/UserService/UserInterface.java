package com.expense.main.UserService;

import com.expense.main.UserModel.UserData;
public interface UserInterface {
     UserData register(UserData register);
     String login(UserData login);
}
