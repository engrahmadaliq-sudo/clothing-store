package com.example.store.controller;

import com.example.store.model.User;
import com.example.store.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/signup")
    public String signupPage(Model model) {
        model.addAttribute("user", new User());
        return "signup";
    }

    @PostMapping("/signup")
    public String signup(@RequestParam String username,
                          @RequestParam String email,
                          @RequestParam String password,
                          Model model) {

        if (userRepository.existsByUsername(username)) {
            model.addAttribute("error", "Username already taken.");
            return "signup";
        }
        if (userRepository.existsByEmail(email)) {
            model.addAttribute("error", "Email already registered.");
            return "signup";
        }

        User user = new User(username, email, passwordEncoder.encode(password));
        userRepository.save(user);

        return "redirect:/login?registered";
    }
}
