package com.expense.main.UserController;

import com.expense.main.UserModel.UserData;
import com.expense.main.UserModel.UserResponse;
import com.expense.main.UserRepository.UserRepository;
import com.expense.main.UserService.UserInterface;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/User")
public class UserController {
  private final UserInterface userInterface;
  private final UserRepository userRepository;
  public UserController(UserInterface userInterface, UserRepository userRepository) {
    this.userInterface = userInterface;
    this.userRepository = userRepository;
  }
  @GetMapping("/{id}")
    public ResponseEntity<UserData> userById(@PathVariable int id) {
      UserData find = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
      return ResponseEntity.ok(find);
  }
  @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserData userData) {
      UserData create = userInterface.register(userData);
      UserResponse Response = new UserResponse();
      Response.setId(create.getId());
      Response.setEmail(create.getEmail());
      return ResponseEntity.ok(Response);
  }
  @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserData loginRequest) {
      String token = userInterface.login(loginRequest);
      return ResponseEntity.ok(token);
  }
}
