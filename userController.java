package com.example.loginregisterapp.controller;

import org.springframework.stereotype.Controller;       // Marks this as a Spring MVC controller
import org.springframework.ui.Model;                  // To pass data to the view (HTML)
import org.springframework.web.bind.annotation.GetMapping;   // To handle GET requests
import org.springframework.web.bind.annotation.PostMapping;  // To handle POST requests
import org.springframework.web.bind.annotation.RequestParam; // To get form data

@Controller // This tells Spring this class handles web requests
public class UserController {

    // Hardcoded test email and password
    private final String TEST_EMAIL = "rahul@gmail.com";
    private final String TEST_PASSWORD = "1234";

    // Show the login page when user visits /login
    @GetMapping("/login")
    public String showLoginForm() {
        return "login"; // Return login.html from templates folder
    }

    // Handle login form submission (POST request)
    @PostMapping("/login")
    public String loginUser(
            @RequestParam("email") String email,       // Get email from form
            @RequestParam("password") String password, // Get password from form
            Model model                               // Model to send data back to view
    ) {
        // Check if input matches the hardcoded test credentials
        if (TEST_EMAIL.equals(email) && TEST_PASSWORD.equals(password)) {
            model.addAttribute("name", "Rahul"); // Pass name to home.html
            return "home"; // Redirect to home page after successful login
        } else {
            model.addAttribute("error", "Invalid email or password"); // Show error on login page
            return "login"; // Stay on login page
        }
    }
}
