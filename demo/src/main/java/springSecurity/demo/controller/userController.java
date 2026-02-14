package springSecurity.demo.controller;


import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import springSecurity.demo.Entity.User;
import springSecurity.demo.Repository.UserRepository;


@RestController
public class userController {

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;

  
    public userController(UserRepository userRepository,
                      PasswordEncoder passwordEncoder) {
    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
}

    @PostMapping("/register")
public User register(@RequestBody User user){
    user.setPassword(
            passwordEncoder.encode(user.getPassword())
        );
    return userRepository.save(user);
}


        
    @PostMapping("/login")
    public String login(@RequestBody User user){
        
        User u = userRepository.findByUsername(user.getUsername());

         if (passwordEncoder.matches(user.getPassword(), u.getPassword())) {
        return "Login success";
    }

        return "Invalid password";
    }
    }
    

