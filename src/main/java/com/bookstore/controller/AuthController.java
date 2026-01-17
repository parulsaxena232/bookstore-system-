package com.bookstore.controller;

import com.bookstore.dto.UserRegistrationDto;
import com.bookstore.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new UserRegistrationDto());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("user") UserRegistrationDto registrationDto,
                          BindingResult result, Model model) {
        if (result.hasErrors()) {
            // Ensure user object is in model for error display
            model.addAttribute("user", registrationDto);
            return "register";
        }

        try {
            userService.registerUser(registrationDto);
            return "redirect:/login?success=true";
        } catch (RuntimeException e) {
            // Ensure user object is in model for error display
            model.addAttribute("user", registrationDto);
            model.addAttribute("error", e.getMessage());
            return "register";
        }
    }
}

