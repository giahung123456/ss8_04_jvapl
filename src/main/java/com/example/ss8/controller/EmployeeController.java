package com.example.ss8.controller;

import com.example.ss8.model.dto.UserRegistrationDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class EmployeeController {




    @GetMapping("/hr/success")
    public String showSuccessPage() {

        return "success";
    }
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new UserRegistrationDto());
        return "register-form";
    }

    @PostMapping("/register")
    public String registerUser(@Valid @ModelAttribute("user") UserRegistrationDto user,
                               BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "register-form";
        }
        return "redirect:/hr/success";
    }
}