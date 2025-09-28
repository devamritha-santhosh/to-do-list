package com.ty.to_do_list;

import com.ty.to_do_list.User;
import com.ty.to_do_list.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final UserService userService;
    public AuthController(UserService userService) { this.userService = userService; }

    @GetMapping("/login")
    public String login() { return "login"; }

    @GetMapping("/register")
    public String registerForm(User user) { return "register"; }

    @PostMapping("/register")
    public String register(User user) {
        // You might want to add validation (unique username etc.)
        userService.save(user);
        return "redirect:/login";
    }
}