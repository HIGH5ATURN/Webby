package com.example.userregistrationapp.controller;

import com.example.userregistrationapp.entity.User;
import com.example.userregistrationapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class DashboardController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/dashboard")
    public String showDashboard(Authentication authentication, Model model) {
        String currentUsername = authentication.getName();
        List<User> allUsers = userService.getAllUsers();
        
        model.addAttribute("currentUser", currentUsername);
        model.addAttribute("users", allUsers);
        
        return "dashboard";
    }
}